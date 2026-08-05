package com.example.rag;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingRequest;
import org.springframework.ai.embedding.EmbeddingResponse;

public class VoyageEmbeddingModel implements EmbeddingModel {
    
    @Override
    public String getName() {
        return "voyage";
    }

    @Override
    public String getDescription() {
        return "Voyage Embedding Model for generating embeddings.";
    }

    @Implementation
    EmbeddingResponse call(EmbeddingRequest request)
    {
        // Implement the logic to generate embeddings using the Voyage model
        // This is a placeholder for the actual implementation
        return new EmbeddingResponse();

    }

}
