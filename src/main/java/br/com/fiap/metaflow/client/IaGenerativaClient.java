package br.com.fiap.metaflow.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Component
public class IaGenerativaClient {

  private final Client geminiClient;
  private final String modelName = "gemini-2.5-flash";

  public IaGenerativaClient(@Value("${gemini.api.key}") String apiKey) {
    this.geminiClient = new Client.Builder().apiKey(apiKey).build();
  }

  public String gerarTexto(String prompt) {
    try {
      GenerateContentResponse response = geminiClient.models.generateContent(
          modelName,
          prompt,
          null);

      String textoGerado = response.text();

      if (textoGerado != null && !textoGerado.isEmpty()) {
        return textoGerado;
      } else {
        throw new RuntimeException("Falha ao obter resposta da API do Gemini ou resposta vazia.");
      }

    } catch (Exception e) {
      throw new RuntimeException("Erro ao comunicar com a API do Google Gemini: " + e.getMessage(), e);
    }
  }
}
