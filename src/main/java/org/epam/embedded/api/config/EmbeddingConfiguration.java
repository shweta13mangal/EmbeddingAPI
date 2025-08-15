package org.epam.embedded.api.config;

import dev.langchain4j.model.azure.AzureOpenAiEmbeddingModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmbeddingConfiguration {

    @Value("${langchain4j.azure-open-ai.epam.embedding-model.api-key}")
    private String apiKey;

    @Value("${langchain4j.azure-open-ai.epam.embedding-model.endpoint}")
    private String apiUrl;

    @Value("${langchain4j.azure-open-ai.epam.embedding-model.deployment-name}")
    private String deploymentName;

    @Bean
    public EmbeddingModel embeddingModel() {
        return AzureOpenAiEmbeddingModel.builder()
                .apiKey(apiKey)
                .endpoint(apiUrl)
                .deploymentName(deploymentName)
                .logRequestsAndResponses(true)
                .build();
    }
}