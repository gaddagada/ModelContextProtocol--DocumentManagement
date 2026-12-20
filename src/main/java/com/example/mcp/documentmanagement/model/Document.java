package com.example.mcp.documentmanagement.model;

import java.time.LocalDateTime;

public record Document(
    String id, 
    String title, 
    String category, 
    String content, 
    LocalDateTime createdAt, 
    LocalDateTime updatedAt
){

}