package com.example.mcp.documentmanagement.mcp;

import com.example.mcp.documentmanagement.model.Document;
import com.example.mcp.documentmanagement.service.DocumentService;
import org.springframework.stereotype.Component;
import org.springframework.ai.mcp.annotation.McpResource;
import java.util.List;

@Component
public class DocumentResources {
    private final DocumentService documentService; 

    public DocumentResources(DocumentService documentService){
        this.documentService = documentService;
    }

    // Resource 1: Read individual document 
    @McpResource(
        uri = "document://{id}", 
        name = "Document Details", 
        description = "Read the complete contents of a document", 
        mimeType = "application/json"
    )
    public String getDocumentResource(String id){
        Document document = 
            documentService.getDocument(id);

        return """
                {
                    "id": "%s",
                    "title": "%s",
                    "category": "%s",
                    "content": "%s",
                    "createdAt": "%s",
                    "updatedAt": "%s"
                }
                """.formatted(
                    escape(document.id()),
                    escape(document.title()),
                    escape(document.category()),
                    escape(document.content()),
                    document.createdAt(),
                    document.updatedAt()

        );
    }

     // Resource 2: Read all documents
    @McpResource(
            uri = "documents://all",
            name = "All Documents",
            description = "Provides access to all available documents",
            mimeType = "application/json"
    )

    public String getAllDocumentsResource() {
        List<Document> documents =
                documentService.getAllDocuments();
        return documents.toString();
    }

    private String escape(String value){
        return value
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "\\r");
    }
}
