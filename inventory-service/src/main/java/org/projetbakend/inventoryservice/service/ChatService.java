package org.projetbakend.inventoryservice.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ChatService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    public ChatService(GoogleGenAiChatModel googleGenAiChatModel, VectorStore vectorStore) {
        this.chatClient = ChatClient.builder(googleGenAiChatModel).build();
        this.vectorStore = vectorStore;
    }

    public String ragChat(String question, List<Document> uploadedDocs) {
        List<Document> similarDocs;
        if (uploadedDocs != null && !uploadedDocs.isEmpty()) {
            similarDocs = uploadedDocs;
        } else {
            similarDocs = vectorStore.similaritySearch(
                    SearchRequest.builder().query(question).topK(4).build()
            );
        }

        String context = similarDocs.stream()
                .map(Document::getText)
                .collect(Collectors.joining(System.lineSeparator()));

        String promptTemplate = """
                You are a helpful assistant for the Inventory Service.
                Answer the following question based only on the provided context.
                If the answer is not in the context, say "I don't have information about that".
                
                Context:
                {context}
                
                Question:
                {question}
                """;

        PromptTemplate template = new PromptTemplate(promptTemplate);
        Prompt prompt = template.create(Map.of("context", context, "question", question));

        return chatClient.prompt(prompt).call().content();
    }

    public String ragChat(String question) {
        List<Document> similarDocs = vectorStore.similaritySearch(
                SearchRequest.builder().query(question).topK(4).build()
        );

        if (similarDocs.isEmpty()) {
            return "I don't have information about that in the Inventory Service.";
        }

        String context = similarDocs.stream()
                .map(Document::getText)
                .collect(Collectors.joining(System.lineSeparator()));

        String promptTemplate = """
                You are a helpful assistant for the Inventory Service.
                Answer the following question based only on the provided context.
                If the answer is not in the context, say "I don't have information about that".
                
                Context:
                {context}
                
                Question:
                {question}
                """;

        PromptTemplate template = new PromptTemplate(promptTemplate);
        Prompt prompt = template.create(Map.of("context", context, "question", question));

        return chatClient.prompt(prompt).call().content();
    }

    public String directChat(String question) {
        PromptTemplate template = new PromptTemplate(question);
        Prompt prompt = template.create();
        return chatClient.prompt(prompt).call().content();
    }

    public List<Document> textifyAndStore(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IOException("Failed to store empty file.");
        }
        Resource pdfResource = new ByteArrayResource(file.getBytes());
        PagePdfDocumentReader pdfReader = new PagePdfDocumentReader(pdfResource);
        List<Document> documents = pdfReader.read();
        TokenTextSplitter splitter = new TokenTextSplitter();
        List<Document> chunks = splitter.apply(documents);
        vectorStore.add(chunks);
        return chunks;
    }
}
