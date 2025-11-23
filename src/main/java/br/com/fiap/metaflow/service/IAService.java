package br.com.fiap.metaflow.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fiap.metaflow.client.IaGenerativaClient;
import br.com.fiap.metaflow.exception.RecursoNaoEncontradoException;
import br.com.fiap.metaflow.model.Checkin;
import br.com.fiap.metaflow.model.Habilidade;
import br.com.fiap.metaflow.model.Meta;
import br.com.fiap.metaflow.model.Usuario;
import br.com.fiap.metaflow.repository.CheckinRepository;
import br.com.fiap.metaflow.repository.MetaRepository;
import br.com.fiap.metaflow.repository.UsuarioRepository;
import jakarta.transaction.Transactional;

@Service
public class IAService {
  private final UsuarioRepository usuarioRepository;
  private final CheckinRepository checkinRepository;
  private final MetaRepository metaRepository;
  private final IaGenerativaClient iaClient;

  @Autowired
  public IAService(UsuarioRepository usuarioRepository, CheckinRepository checkinRepository,
      MetaRepository metaRepository,
      IaGenerativaClient iaClient) {
    this.usuarioRepository = usuarioRepository;
    this.checkinRepository = checkinRepository;
    this.metaRepository = metaRepository;
    this.iaClient = iaClient;
  }

  private record DadosUsuario(Usuario usuario, List<Checkin> checkins, List<Meta> metas, List<Habilidade> habilidades) {
  }

  @Transactional
  private DadosUsuario buscarDadosDoUsuario(Long usuarioId) {
    Usuario usuario = usuarioRepository.findById(usuarioId)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

    List<Checkin> checkins = usuario.getCheckins();
    List<Meta> metas = usuario.getMetas();
    List<Habilidade> habilidades = usuario.getHabilidades();

    return new DadosUsuario(usuario, checkins, metas, habilidades);
  }

  public String gerarRelatorioPersonalizado(Long usuarioId) {
    DadosUsuario dados = buscarDadosDoUsuario(usuarioId);
    Usuario usuario = dados.usuario();
    List<Checkin> checkins = dados.checkins();
    List<Meta> metas = dados.metas();
    List<Habilidade> habilidades = dados.habilidades();

    double humorMedio = checkins.stream().mapToInt(Checkin::getHumor).average().orElse(0);
    double estresseMedio = checkins.stream().mapToInt(Checkin::getNivelEstresse).average().orElse(0);
    double sonoMedio = checkins.stream().mapToInt(Checkin::getQualidadeSono).average().orElse(0);

    long metasConcluidas = metas.stream().filter(m -> m.getStatus() == Meta.Status.CONCLUIDA).count();
    long metasAtivas = metas.stream().filter(m -> m.getStatus() == Meta.Status.ATIVA).count();

    String prompt = """
            Gere um relatório de bem-estar personalizado para o usuário %s.
            Dados recentes:
            - Humor médio: %.1f
            - Nível médio de estresse: %.1f
            - Qualidade média do sono: %.1f
            - Metas ativas: %d
            - Metas concluídas: %d
            - Habilidades em aprendizado: %d
            Analise padrões emocionais e produtivos.
            Ofereça recomendações práticas para melhorar equilíbrio entre trabalho, aprendizado e lazer.
        """.formatted(
        usuario.getNome(),
        humorMedio, estresseMedio, sonoMedio,
        metasAtivas, metasConcluidas,
        habilidades.stream().filter(Habilidade::getEmAprendizado).count());
    return iaClient.gerarTexto(prompt);
  }

  public String gerarRecomendacoes(Long usuarioId) {
    DadosUsuario dados = buscarDadosDoUsuario(usuarioId);
    Usuario usuario = dados.usuario();
    List<Meta> metas = dados.metas();
    List<Habilidade> habilidades = dados.habilidades();

    String resumoHabilidades = habilidades.stream()
        .map(h -> h.getNome() + " (nível: " + h.getNivelAtual() + " → " + h.getNivelDesejado() + ")")
        .collect(Collectors.joining(", "));

    String resumoMetas = metas.stream()
        .map(m -> m.getTitulo() + " - " + m.getCategoria())
        .collect(Collectors.joining(", "));

    String prompt = """
            Usuário: %s
            Objetivo de carreira: %s
            Habilidades atuais: %s
            Metas definidas: %s
            Gere recomendações de cursos e habilidades que podem apoiar esses objetivos.
            Foque em recursos online (Coursera, Alura, Udemy, RocketSeat) e competências do futuro.
            Retorne em formato de lista com justificativas.
        """.formatted(
        usuario.getNome(),
        usuario.getObjetivoCarreira(),
        resumoHabilidades,
        resumoMetas);

    return iaClient.gerarTexto(prompt);
  }

  public String gerarAnaliseEngajamento() {
    long totalUsuarios = usuarioRepository.count();
    long totalCheckins = checkinRepository.count();
    long totalMetas = metaRepository.count();

    long metasConcluidas = metaRepository.countByStatus(Meta.Status.CONCLUIDA);
    List<Object[]> resultados = metaRepository.countMetasPorCategoria();
    Map<Meta.Categoria, Long> categorias = resultados.stream()
        .collect(Collectors.toMap(
            r -> (Meta.Categoria) r[0],
            r -> (Long) r[1]));

    double mediaCheckinsPorUsuario = totalUsuarios > 0 ? (double) totalCheckins / totalUsuarios : 0;
    double taxaConclusaoMetas = totalMetas > 0 ? (double) metasConcluidas / totalMetas * 100 : 0;

    String prompt = """
            Gere um relatório analítico sobre o engajamento dos usuários no app de bem-estar.
            Dados agregados:
            - Usuários registrados: %d
            - Total de check-ins: %d
            - Check-ins médios por usuário: %.2f
            - Metas totais: %d (%.1f%% concluídas)
            - Categorias de metas mais usadas: %s
            Analise se o app está promovendo constância nos hábitos e engajamento emocional.
            Sugira melhorias para aumentar retenção e interação.
        """.formatted(
        totalUsuarios, totalCheckins, mediaCheckinsPorUsuario,
        totalMetas, taxaConclusaoMetas,
        categorias.toString());

    return iaClient.gerarTexto(prompt);
  }
}
