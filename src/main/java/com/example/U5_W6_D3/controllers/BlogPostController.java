package com.example.U5_W6_D3.controllers;

import com.example.U5_W6_D3.entities.BlogPost;
import com.example.U5_W6_D3.exceptions.BadRequestException;
import com.example.U5_W6_D3.payloads.BlogPostDTO;
import com.example.U5_W6_D3.services.BlogPostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/blogPosts")
public class BlogPostController {

    @Autowired
    private BlogPostService blogPostService;

    // GET /blogPosts
    @GetMapping
    public List<BlogPost> getAllBlogPosts() {
        return blogPostService.findAll();
    }

    // GET /blogPosts/{id}
    @GetMapping("/{id}")
    public BlogPost getBlogPostById(@PathVariable UUID id) {
        return blogPostService.findById(id);
    }

    // POST /blogPosts
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BlogPost createBlogPost(@RequestBody @Valid BlogPostDTO blogPostDTO, BindingResult validation) {
        if (validation.hasErrors()) {
            String messages = validation.getAllErrors().stream()
                    .map(ObjectError::getDefaultMessage)
                    .collect(Collectors.joining(", "));
            throw new BadRequestException(messages);
        }
        return blogPostService.save(blogPostDTO);
    }

    // PUT /blogPosts/{id}
    @PutMapping("/{id}")
    public BlogPost updateBlogPost(@PathVariable UUID id, @RequestBody @Valid BlogPostDTO blogPostDTO, BindingResult validation) {
        if (validation.hasErrors()) {
            String messages = validation.getAllErrors().stream()
                    .map(ObjectError::getDefaultMessage)
                    .collect(Collectors.joining(", "));
            throw new BadRequestException(messages);
        }
        return blogPostService.findByIdAndUpdate(id, blogPostDTO);
    }

    // DELETE /blogPosts/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBlogPost(@PathVariable UUID id) {
        blogPostService.findByIdAndDelete(id);
    }
}
