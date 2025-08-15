package org.epam.embedded.api.controller;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.output.Response;
import org.epam.embedded.api.config.EmbeddingConfiguration;
import org.epam.embedded.api.model.EmbeddingRequest;
import org.epam.embedded.api.model.EmbeddingResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class EmbeddingControllerTest {

    private EmbeddingConfiguration embeddingConfiguration;
    private EmbeddingController embeddingController;

    @BeforeEach
    void setUp() {
        embeddingConfiguration = mock(EmbeddingConfiguration.class);
        EmbeddingModel mockEmbeddingModel = mock(EmbeddingModel.class);
        when(embeddingConfiguration.embeddingModel()).thenReturn(mockEmbeddingModel);
        embeddingController = new EmbeddingController(embeddingConfiguration);
    }

    @Test
    void testGenerateEmbedding() {
        // Arrange
        EmbeddingRequest request = new EmbeddingRequest();
        request.setInput("Test input for embedding");
        float[] mockEmbeddingVector = {1.0f, 2.0f, 3.0f};
        Embedding mockEmbedding = new Embedding(mockEmbeddingVector);
        Response<Embedding> mockResponse = Response.from(mockEmbedding);

        when(embeddingConfiguration.embeddingModel().embed(request.getInput())).thenReturn(mockResponse);

        // Act
        ResponseEntity<?> responseEntity = embeddingController.generateEmbedding(request);

        // Assert
        assertEquals(200, responseEntity.getStatusCodeValue());
        EmbeddingResponse responseBody = (EmbeddingResponse) responseEntity.getBody();
        assert responseBody != null;
        assertEquals(3, responseBody.getEmbeddings().length);
        assertEquals(1.0, responseBody.getEmbeddings()[0]);
        assertEquals(2.0, responseBody.getEmbeddings()[1]);
        assertEquals(3.0, responseBody.getEmbeddings()[2]);

        verify(embeddingConfiguration.embeddingModel(), times(1)).embed(request.getInput());
    }
}