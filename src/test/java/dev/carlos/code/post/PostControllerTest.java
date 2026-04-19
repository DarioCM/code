package dev.carlos.code.post;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PostController.class)
class PostControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    PostService postService;

    @Test
    void getAllPosts_returnsList() throws Exception {
        given(postService.getAllPosts())
                .willReturn(List.of(new Post(1, 1, "Test Title", "Test Body")));

        mockMvc.perform(get("/api/posts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Test Title"));
    }

    @Test
    void getPostById_returnsPost() throws Exception {
        given(postService.getPostById(1))
                .willReturn(new Post(1, 1, "Test Title", "Test Body"));

        mockMvc.perform(get("/api/posts/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getPostById_notFound_returns404() throws Exception {
        given(postService.getPostById(999)).willReturn(null);

        mockMvc.perform(get("/api/posts/999"))
                .andExpect(status().isNotFound());
    }
}
