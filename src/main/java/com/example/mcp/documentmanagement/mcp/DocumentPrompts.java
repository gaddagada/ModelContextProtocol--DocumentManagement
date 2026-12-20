package com.example.mcp.documentmanagement.mcp;

import com.example.mcp.documentmanagement.model.Document;
import com.example.mcp.documentmanagement.service.DocumentService;

import org.springframework.stereotype.Component;

import org.springframework.ai.mcp.annotation.McpPrompt;
import org.springframework.ai.mcp.annotation.McpArg;

import io.modelcontextprotocol.spec.McpSchema.GetPromptResult;
import io.modelcontextprotocol.spec.McpSchema.PromptMessage;
import io.modelcontextprotocol.spec.McpSchema.Role;
import io.modelcontextprotocol.spec.McpSchema.TextContent;

import java.util.List;

@Component
public class DocumentPrompts {

    private final DocumentService documentService;

    public DocumentPrompts(DocumentService documentService) {
        this.documentService = documentService;
    }

    // Prompt 1: Summarize document
    @McpPrompt(
            name = "summarize_document",
            description = "Generate a summary of a document"
    )
    public GetPromptResult summarizeDocument(

            @McpArg(
                    name = "documentId",
                    description = "Document ID",
                    required = true
            )
            String documentId,

            @McpArg(
                    name = "summaryLength",
                    description = "Desired summary length",
                    required = false
            )
            String summaryLength) {

        Document document =
                documentService.getDocument(documentId);

        String length = summaryLength == null
                ? "a few paragraphs"
                : summaryLength;

        String prompt = """
                You are a professional document analyst.

                Summarize the following document.

                Document Title: %s

                Category: %s

                Summary Length: %s

                Document Content:

                %s

                Provide the following:

                1. Main purpose of the document.
                2. Important concepts.
                3. Key takeaways.
                4. Important conclusions.

                Keep the explanation clear and structured.
                """.formatted(
                document.title(),
                document.category(),
                length,
                document.content()
        );

        return GetPromptResult.builder(
                List.of(
                        new PromptMessage(
                                Role.USER,
                                TextContent.builder(prompt).build()
                        )
                )
        )
        .description("Document summarization prompt")
        .build();
    }

    // Prompt 2: Analyze document
    @McpPrompt(
            name = "analyze_document",
            description = "Analyze a document and identify its important information"
    )
    public GetPromptResult analyzeDocument(

            @McpArg(
                    name = "documentId",
                    description = "Document ID",
                    required = true
            )
            String documentId) {

        Document document =
                documentService.getDocument(documentId);

        String prompt = """
                Act as an experienced technical document analyst.

                Analyze the following document.

                Title: %s

                Category: %s

                Content:

                %s

                Explain:

                1. What is this document about?
                2. What problem does it address?
                3. What are its major concepts?
                4. What are its advantages?
                5. What are its limitations?
                6. What are the main takeaways?

                Provide a detailed but understandable explanation.
                """.formatted(
                document.title(),
                document.category(),
                document.content()
        );

        return GetPromptResult.builder(
                List.of(
                        new PromptMessage(
                                Role.USER,
                                TextContent.builder(prompt).build()
                        )
                )
        )
        .description("Document analysis prompt")
        .build();
    }
}