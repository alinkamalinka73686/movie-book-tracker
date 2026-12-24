package com.example.movie_tracker;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class MovieControllerTest {

    private MovieRepository repo;
    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        repo = mock(MovieRepository.class);
        mvc = MockMvcBuilders
                .standaloneSetup(new MovieController(repo, mock(BookService.class)))
                .build();
    }

    @Test
    void createReturns201() throws Exception {
        when(repo.save(any(Movie.class))).thenReturn(new Movie());

        mvc.perform(post("/api/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Dune\",\"year\":2021}"))
                .andExpect(status().isCreated());
    }

    @Test
    void blankTitleReturns400() throws Exception {
        mvc.perform(post("/api/movies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"\"}"))
                .andExpect(status().isBadRequest());

        verify(repo, never()).save(any());
    }

    @Test
    void missingMovieReturns404() throws Exception {
        when(repo.findById(99L)).thenReturn(Optional.empty());

        mvc.perform(get("/api/movies/99"))
                .andExpect(status().isNotFound());
    }
}
