
package com.sch.studentcollaborationhub.service;

import tools.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import java.time.Duration;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.Map;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = createRestTemplate();

private RestTemplate createRestTemplate() {
    SimpleClientHttpRequestFactory factory =
            new SimpleClientHttpRequestFactory();

    factory.setConnectTimeout(Duration.ofSeconds(10));
    factory.setReadTimeout(Duration.ofSeconds(240));

    return new RestTemplate(factory);
}

    public String generateSummary(String text) {

    int maxLength = 12000;

    if (text != null && text.length() > maxLength) {
        text = text.substring(0, maxLength);
    }

    String prompt = """
            You are a helpful study assistant.
            Summarize the following study material in simple English.
            Give a clear heading and 5-8 bullet points.
            Use only information from the provided material.

            Study material:
            """ + text;

    return generateContent(prompt);
}

    public String generateQuestions(String text) {
        String prompt = """
                You are a helpful college study assistant.
                Based only on the study material below, generate:
                1. Five short-answer questions.
                2. Five multiple-choice questions with four options each.
                3. An answer key at the end.
                Use simple English and clear formatting.

                Study material:
                """ + text;

        return generateContent(prompt);
    }

private String generateContent(String prompt) {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    headers.set("x-goog-api-key", apiKey);

    Map<String, Object> requestBody = Map.of(
            "contents", List.of(
                    Map.of("parts", List.of(
                            Map.of("text", prompt)
                    ))
            )
    );

    HttpEntity<Map<String, Object>> request =
            new HttpEntity<>(requestBody, headers);

    long apiStart = System.currentTimeMillis();

    try {
        JsonNode response = restTemplate.postForObject(
                apiUrl, request, JsonNode.class
        );

        System.out.println("Gemini Response Received In: "
                + (System.currentTimeMillis() - apiStart) + " ms");

        if (response == null
                || !response.path("candidates").isArray()
                || response.path("candidates").isEmpty()) {
            throw new RuntimeException(
                    "Gemini did not return a response. Please try again."
            );
        }

        return response.path("candidates")
                .get(0)
                .path("content")
                .path("parts")
                .get(0)
                .path("text")
                .asString();

    } catch (HttpClientErrorException.TooManyRequests e) {

        System.out.println("Gemini API daily quota exceeded.");

        return "AI service is temporarily unavailable because the daily usage limit has been reached. Please try again later.";

    } catch (HttpClientErrorException e) {

        System.out.println("Gemini API Error: " + e.getStatusCode());

        return "AI service is temporarily unavailable. Please try again later.";
    }
}

}
    