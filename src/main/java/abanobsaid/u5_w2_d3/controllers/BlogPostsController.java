package abanobsaid.u5_w2_d3.controllers;

import abanobsaid.u5_w2_d3.entities.BlogPost;
import abanobsaid.u5_w2_d3.payloads.NewBlogPostPayload;
import abanobsaid.u5_w2_d3.services.BlogPostsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/blogPosts")
public class BlogPostsController {

    @Autowired
    private BlogPostsService blogPostsService;

    @GetMapping
    public Page<BlogPost> getBlogPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        return this.blogPostsService.findAll(page, size, sortBy);
    }

    @GetMapping("/{blogPostId}")
    public BlogPost getBlogPostById(@PathVariable UUID blogPostId) {
        return this.blogPostsService.findById(blogPostId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BlogPost createBlogPost(@RequestBody NewBlogPostPayload body) {
        return this.blogPostsService.save(body);
    }

    @PutMapping("/{blogPostId}")
    public BlogPost findByIdAndUpdate(@PathVariable UUID blogPostId, @RequestBody NewBlogPostPayload body) {
        return this.blogPostsService.findByIdAndUpdate(blogPostId, body);
    }

    @DeleteMapping("/{blogPostId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void findByIdAndDelete(@PathVariable UUID blogPostId) {
        this.blogPostsService.findByIdAndDelete(blogPostId);
    }
}