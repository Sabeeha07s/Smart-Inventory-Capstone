package com.talentnext.app;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
 @Entity public class Notification { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @NotBlank public String message; public java.time.Instant createdAt; }