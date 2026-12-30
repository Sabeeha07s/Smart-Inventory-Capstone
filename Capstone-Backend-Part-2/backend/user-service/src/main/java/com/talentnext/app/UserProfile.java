package com.talentnext.app;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
 @Entity public class UserProfile { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @NotBlank public String username; @NotBlank public String fullName; @NotBlank @Email public String email; @NotBlank public String role; }