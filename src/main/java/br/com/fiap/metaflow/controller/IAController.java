package br.com.fiap.metaflow.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.metaflow.service.IAService;

@RestController
@CrossOrigin(origins = "http://localhost:8081")
@RequestMapping(value = "/ia")
public class IAController {

  private final IAService iaService;

  @Autowired
  public IAController(IAService iaService) {
    this.iaService = iaService;
  }

  @GetMapping("/relatorio-personalizado/{usuarioId}")
  public ResponseEntity<String> gerarRelatorioPersonalizado(@PathVariable("usuarioId") Long usuarioId) {
    String relatorio = iaService.gerarRelatorioPersonalizado(usuarioId);
    return ResponseEntity.ok(relatorio);
  }

  @GetMapping("/recomendacoes-carreira/{usuarioId}")
  public ResponseEntity<String> gerarRecomendacoes(@PathVariable("usuarioId") Long usuarioId) {
    String recomendacoes = iaService.gerarRecomendacoes(usuarioId);
    return ResponseEntity.ok(recomendacoes);
  }

  @GetMapping("/analise-engajamento")
  public ResponseEntity<String> gerarAnaliseEngajamento() {
    String analise = iaService.gerarAnaliseEngajamento();
    return ResponseEntity.ok(analise);
  }
}
