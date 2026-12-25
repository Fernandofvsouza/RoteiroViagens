package com.roteiroViagens.RoteiroViagens.service;


import com.roteiroViagens.RoteiroViagens.dto.ViagemRequest;
import com.roteiroViagens.RoteiroViagens.exception.InvalidResponseException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import tools.jackson.databind.JsonNode;

import java.util.Map;

@Service
public class ViagemService {
    private final WebClient webClient;

    @Value("${openai.model}")
    private String openAiModel;

    public ViagemService(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<String> gerarRoteiro(ViagemRequest viagemRequest) {
        String input = "Cria um roteiro de viagem para " + viagemRequest.getDestino() + " com duração de " + viagemRequest.getQuantidadeDeDias() + " dias. " +
                "O orçamento total disponível é de " + viagemRequest.getOrcamento() + " " + viagemRequest.getMoeda() + " e o estilo de viagem é " +
                viagemRequest.getEstiloViagem() + "." +
                " Organiza o roteiro dia a dia, " +
                "indicando para cada dia as atividades sugeridas, as refeições e uma estimativa de custo. " +
                "No final, apresenta o custo total estimado e diz se cabe no orçamento.";

        String instructions = "Atue como um guia experiente de viagens, " +
                "fale em português do Brasil, " +
                "seja objetivo sem conversa de introdução," +
                " e deixe claro que os preços são estimativas e tome cuidado para não inventar locais.";
        Map<String, Object> requestBody = Map.of("input", input,
                "instructions", instructions,
                "model", openAiModel);
    return webClient
            .post()
            .bodyValue(requestBody)
            .retrieve()
            .bodyToMono(JsonNode.class)
            .map(resposta -> extrairTexto(resposta));

}
    private String extrairTexto (JsonNode node) {
        JsonNode listOutput = node.path("output");
        for(JsonNode element : listOutput) {
            String type = element.path("type").asString();
            if(type.equals("message")) {
                JsonNode contentNode = element.path("content");
                JsonNode firstNode = contentNode.path(0);
                String text = firstNode.path("text").asString();
                return text;
            }
        }
        throw new InvalidResponseException("A resposta da OpenAI não contém nenhum elemento do tipo 'message'");
    }
}
