package com.talentnext.app;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
 @Entity public class Supplier { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @NotBlank public String name; @NotBlank @Email public String email; @NotBlank public String phone; public String address; }