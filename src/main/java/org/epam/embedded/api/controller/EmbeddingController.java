package org.epam.embedded.api.controller;


import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.output.Response;
import org.epam.embedded.api.config.EmbeddingConfiguration;
import org.epam.embedded.api.model.EmbeddingRequest;
import org.epam.embedded.api.model.EmbeddingResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EmbeddingController {

    private final EmbeddingConfiguration embeddingConfigurations;

    public EmbeddingController(EmbeddingConfiguration embeddingConfigurations) {
        this.embeddingConfigurations = embeddingConfigurations;
    }

    @PostMapping("/generate-embedding")
    public ResponseEntity<?> generateEmbedding(@RequestBody EmbeddingRequest request) {
            Response<Embedding> response = embeddingConfigurations.embeddingModel().embed(request.getInput());
            return ResponseEntity.ok(new EmbeddingResponse(convertFloatArrayToDoubleArray(response.content().vector())));
    }

    private double[] convertFloatArrayToDoubleArray(float[] floatArray) {
        double[] doubleArray = new double[floatArray.length];
        for (int i = 0; i < floatArray.length; i++) {
            doubleArray[i] = floatArray[i];
        }
        return doubleArray;
    }
}
