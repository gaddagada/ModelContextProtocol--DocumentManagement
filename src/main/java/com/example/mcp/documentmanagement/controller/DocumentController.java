package com.example.mcp.documentmanagement.controller;

import com.example.mcp.documentmanagement.model.Document;
import com.example.mcp.documentmanagement.service.DocumentService;
import org.springframework.web.bind.annotation.*;
import java.util.List; 

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @GetMapping
    public List<Document> getAll() {
        return documentService.getAllDocuments();
    }

    @GetMapping("/{id}")
    public Document getById(@PathVariable String id) {
        return documentService.getDocument(id);
    }
}
