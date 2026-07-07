package andreasaderi.L2.controllers;

import andreasaderi.L2.entities.Blog;
import andreasaderi.L2.payloads.BlogPayload;
import andreasaderi.L2.services.BlogService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blogs")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @GetMapping
    public List<Blog> findAll() {
        return blogService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Blog createBlog(@RequestBody BlogPayload body) {
        return blogService.saveBlog(body);
    }

    @GetMapping("/{id}")
    public Blog findById(@PathVariable long id) {
        return blogService.findById(id);
    }
}
