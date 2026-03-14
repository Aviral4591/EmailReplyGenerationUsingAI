package com.email.EmailGenUsingAI;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.exc.JsonNodeException;


@Service
public class EmailGenService {

    private final WebClient webClient;
    private final String apiKey;

    public EmailGenService(WebClient.Builder webClientBuilder,
                           @Value("${gemini.api.url}") String baseUrl,
                           @Value("${gemini.api.key}") String apiKey){
        this.apiKey=apiKey;
        this.webClient= webClientBuilder.baseUrl(baseUrl).build();
    }

    public String generateEmailReply(EmailRequest emailRequest) {

        String prompt=buildPrompt(emailRequest);

        String requestBody=String.format("""
                {
                    "contents": [
                      {
                        "parts": [
                          {
                            "text": "%s"
                          }
                        ]
                      }
                    ]
                  }""",prompt);

        String response=webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1beta/models/gemini-3-flash-preview:generateContent")
                         .build())
                .header("x-goog-api-key",apiKey)
                .header("Content-Type","application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return extractResponseContent(response);


    }

    private String extractResponseContent(String response) {

        try{
            ObjectMapper mapper=new ObjectMapper();
            JsonNode root=mapper.readTree(response);
            return root.path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();
        } catch (JsonNodeException e) {
            throw new RuntimeException(e);
        }
    }

    private String buildPrompt(EmailRequest emailRequest) {

        StringBuilder prompt=new StringBuilder();
        prompt.append("Generate a professional email reply for following email");
        if(emailRequest.getTone()!=null && !emailRequest.getTone().isEmpty()){
            prompt.append("Use a ").append(emailRequest.getTone()).append("tone .");
        }
        prompt.append("original email: \n").append(emailRequest.getEmailContent());

        return prompt.toString();
    }
}
