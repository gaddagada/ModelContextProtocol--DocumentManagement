package com.example.mcp.documentmanagement.service;

import com.example.mcp.documentmanagement.model.Document;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
@Service
public class DocumentService {
    private final Map<String, Document> documents = 
        new ConcurrentHashMap<>(); 
    
    // Create document 
    public Document createDocument(
        String title, 
        String category, 
        String content
    ) {
        String id = UUID.randomUUID().toString();
        LocalDateTime now = LocalDateTime.now();
        Document document = new Document(id, title, category, content, now, now);
        documents.put(id, document);
        return document;
    }

    // Retrieve document by ID 
    public Document getDocument(String id){
        Document document = documents.get(id);

        if(document == null){
            throw new IllegalArgumentException("Document not found with ID: " + id);
        }
        return document;
    }

    // Retrieve all documents 
    public List<Document> getAllDocuments(){
        return documents.values()
            .stream().sorted((a,b) -> 
                a.createdAt().compareTo(b.createdAt()))
            .toList();
    }

    // Search documents 
    public List<Document> searchDocuments(String keyword){
        if(keyword == null || keyword.isBlank()){
            return List.of();
        }
        String searchKeyword = keyword.toLowerCase(); 

        return documents.values() 
            .stream()
            .filter(document -> 
                    document.title().toLowerCase()
                            .contains(searchKeyword)
                    ||
                    document.content().toLowerCase()
                            .contains(searchKeyword)
                    ||
                    document.category().toLowerCase()
                            .contains(searchKeyword)
            )
            .toList();
    }

    // Update document 
    public Document updateDocument(
        String id, 
        String title, 
        String category, 
        String content ){
            Document existing = documents.get(id);

            Document updated = new Document(
                id, title, category, content, existing.createdAt(), LocalDateTime.now());

            documents.put(id, updated);
            return updated;
    }

    // Delete document
    public String deleteDocument(String id) {
        Document removed = documents.remove(id);
        if (removed == null) {
            throw new IllegalArgumentException(
                    "Document not found: " + id
            );
        }
        return "Document deleted successfully: " + id;
    }

    // Search documents by category
    public List<Document> getDocumentsByCategory(
            String category) {
        return documents.values()
                .stream()
                .filter(document ->
                        document.category()
                                .equalsIgnoreCase(category))
                .toList();
    }

}