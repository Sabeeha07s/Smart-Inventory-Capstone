package com.talentnext.app;
import jakarta.persistence.*; import java.time.Instant;
@Entity public class Movement { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long stockId; public String direction; public int quantity; public int balance; public String performedBy; public Instant createdAt; }