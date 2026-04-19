package dev.carlos.code.post;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class PostService {

    private final RestClient client;

    public PostService(RestClient jsonPlaceholderClient) {
        this.client = jsonPlaceholderClient;
    }

    @Cacheable("posts")
    public List<Post> getAllPosts() {
        return client.get()
                .uri("/posts")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    @Cacheable(value = "posts", key = "#id")
    public Post getPostById(int id) {
        return client.get()
                .uri("/posts/{id}", id)
                .retrieve()
                .body(Post.class);
    }
}
