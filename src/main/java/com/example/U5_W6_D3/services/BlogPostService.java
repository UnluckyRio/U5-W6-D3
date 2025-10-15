package com.example.U5_W6_D3.services;

import com.example.U5_W6_D3.entities.Author;
import com.example.U5_W6_D3.entities.BlogPost;
import com.example.U5_W6_D3.exceptions.NotFoundException;
import com.example.U5_W6_D3.payloads.BlogPostDTO;
import com.example.U5_W6_D3.repositories.BlogPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BlogPostService {

    @Autowired
    private BlogPostRepository blogPostRepository;

    @Autowired
    private AuthorService authorService;

    // GET - Lista blog posts
    public List<BlogPost> findAll() {
        return blogPostRepository.findAll();
    }

    // GET - Singolo blog post
    public BlogPost findById(UUID id) {
        return blogPostRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Blog post con id " + id + " non trovato"));
    }

    // POST - Crea blog post
    public BlogPost save(BlogPostDTO blogPostDTO) {
        // Cerca l'autore
        Author author = authorService.findById(blogPostDTO.authorId());

        BlogPost blogPost = new BlogPost();
        blogPost.setTitolo(blogPostDTO.title());
        blogPost.setContenuto(blogPostDTO.content());
        blogPost.setTempoDiLettura(blogPostDTO.readingTime());
        blogPost.setAuthor(author);

        // Impostazioni di default per campi non nel DTO
        blogPost.setCategoria("General");
        blogPost.setCover("https://picsum.photos/200/300");

        return blogPostRepository.save(blogPost);
    }

    // PUT - Modifica blog post
    public BlogPost findByIdAndUpdate(UUID id, BlogPostDTO blogPostDTO) {
        BlogPost blogPost = this.findById(id);

        // Cerca l'autore
        Author author = authorService.findById(blogPostDTO.authorId());

        blogPost.setTitolo(blogPostDTO.title());
        blogPost.setContenuto(blogPostDTO.content());
        blogPost.setTempoDiLettura(blogPostDTO.readingTime());
        blogPost.setAuthor(author);

        return blogPostRepository.save(blogPost);
    }

    // DELETE - Elimina blog post
    public void findByIdAndDelete(UUID id) {
        BlogPost blogPost = this.findById(id);
        blogPostRepository.delete(blogPost);
    }
}

