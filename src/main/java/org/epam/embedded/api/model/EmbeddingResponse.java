package org.epam.embedded.api.model;

public class EmbeddingResponse {
    private double[] embeddings;

    public EmbeddingResponse(double[] embeddings) {
        this.embeddings = embeddings;
    }

    public double[] getEmbeddings() {
        return embeddings;
    }

    public void setEmbeddings(double[] embeddings) {
        this.embeddings = embeddings;
    }
}