package com.example.rag;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.segment.TextSegment;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;

import dev.langchain4j.rag.content.retriever.ContentRetriever;

import dev.langchain4j.service.AiServices;

import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;

import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;

import dev.langchain4j.data.document.splitter.DocumentSplitters;

import java.time.Duration;

public class App {

    public static void main(String[] args)
            throws Exception {

        String pdfText =
                PDFLoader.load(
                        "docs/Raghvendra_Dixit_Staff_Tech_Lead_Resume.pdf");

        Document document =
                Document.from(pdfText);

        OllamaEmbeddingModel embeddingModel =
                OllamaEmbeddingModel.builder()
                        .baseUrl(
                                "http://localhost:11434")
                        .modelName(
                                "nomic-embed-text")
                        .timeout(
                                Duration.ofMinutes(2))
                        .build();

        EmbeddingStore<TextSegment> store =
                new InMemoryEmbeddingStore<>();

        EmbeddingStoreIngestor ingestor =
                EmbeddingStoreIngestor.builder()
                        .documentSplitter(
                                DocumentSplitters.recursive(
                                        500,
                                        50))
                        .embeddingModel(
                                embeddingModel)
                        .embeddingStore(
                                store)
                        .build();

        ingestor.ingest(document);

        ContentRetriever retriever =
                dev.langchain4j.rag.content.retriever
                        .EmbeddingStoreContentRetriever
                        .builder()
                        .embeddingStore(store)
                        .embeddingModel(
                                embeddingModel)
                        .build();

        ChatLanguageModel chatModel =
                OllamaChatModel.builder()
                        .baseUrl(
                                "http://localhost:11434")
                        .modelName(
                                "llama3")
                        .timeout(
                                Duration.ofMinutes(2))
                        .build();

        Assistant assistant =
                AiServices.builder(
                                Assistant.class)
                        .chatLanguageModel(
                                chatModel)
                        .contentRetriever(
                                retriever)
                        .chatMemory(
                                MessageWindowChatMemory
                                        .withMaxMessages(10))
                        .build();

        String answer =
                assistant.chat(
                        "Who is Raghvendra Dixit?");

        System.out.println(answer);
    }
}
