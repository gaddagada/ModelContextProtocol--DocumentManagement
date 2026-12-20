package com.example.mcp.documentmanagement.mcp;

import com.example.mcp.documentmanagement.model.Document;
import com.example.mcp.documentmanagement.service.DocumentService;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DocumentTools {

    private final DocumentService documentService;

    public DocumentTools(DocumentService documentService) {
        this.documentService = documentService;
    }

    // Tool 1: Create Document
    @McpTool(
        name = "create_document",
        description = "Create a new document with a title, category, and content"
    )
    public Document createDocument(

        @McpToolParam(
            description = "Document title",
            required = true
        )
        String title,

        @McpToolParam(
            description = "Document category",
            required = true
        )
        String category,

        @McpToolParam(
            description = "Document content",
            required = true
        )
        String content

    ) {

        return documentService.createDocument(
            title,
            category,
            content
        );
    }

    // Tool 2: Get document 
    @McpTool(
        name = "get_document", 
        description = "Retrieve a document using its document ID"
    )
    public Document getDocument(
        @McpToolParam(
            description = "Unique document ID",
            required = true
        )
        String id){
            return documentService.getDocument(id);
        }
    
    // Tool 3: Get all documents 
    @McpTool(
        name = "get_all_documents", 
        description = "Retrieve all documents from the document management system"
    )
    public List<Document> getAllDocuments(){
        return documentService.getAllDocuments();
    } 

    // Tool 4: Search documents 
    @McpTool(
        name = "search_documents", 
        description = "Search for documents using a keyword in the title, category, or content"
    )
    public List<Document> searchDocuments(
        @McpToolParam(
            description = "Keyword to search for in documents",
            required = true
        )
        String keyword){
            return documentService.searchDocuments(keyword);
        }

    // Tool 5: Update document
    @McpTool(
        name = "update_document",
        description = "Update an existing document using its ID"
    )
    public Document updateDocument(
        @McpToolParam(
                    description = "Document ID",
                    required = true
            )
            String id,

            @McpToolParam(
                    description = "Updated document title",
                    required = true
            )
            String title,

            @McpToolParam(
                    description = "Updated document category",
                    required = true
            )
            String category,

            @McpToolParam(
                    description = "Updated document content",
                    required = true
            )

            String content) {
                return documentService.updateDocument(
                        id, title, category, content);
    }
    
    // Tool 6: Delete document 
    @McpTool(
        name = "delete_document",
        description = "Delete a document using its document ID", 
        annotations = @McpTool.McpAnnotations(
            readOnlyHint = false, 
            destructiveHint = true
        )
    )
    public String deleteDocument(
        @McpToolParam(
            description = "Document ID to delete", 
            required = true
        )
        String id ){
            return documentService.deleteDocument(id);
    }
    

    // Tool 7: Get document count
    @McpTool(
            name = "get_documents_by_category",
            description = "Retrieve documents belonging to a specific category"
    )

    public List<Document> getDocumentsByCategory(
            @McpToolParam(
                    description = "Document category",
                    required = true
            )
            String category) {
        return documentService.getDocumentsByCategory(category);

    }
}