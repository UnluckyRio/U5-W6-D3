package com.example.U5_W6_D3.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "blog_posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BlogPost {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String categoria;

    @Column(nullable = false)
    private String titolo;

    @Column(nullable = false)
    private String cover;

    @Column(nullable = false, length = 5000)
    private String contenuto;

    @Column(name = "tempo_di_lettura", nullable = false)
    private int tempoDiLettura;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;
}
