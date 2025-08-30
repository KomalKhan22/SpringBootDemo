package com.example.test;



import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testSaveBooks() throws Exception {
        ModelDto dto = new ModelDto();
        dto.setBookName("Spring Boot in Action");

        Mockito.when(bookService.saveData(any(ModelDto.class))).thenReturn("successfully saved ");

        mockMvc.perform(post("/book/save")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(content().string("successfully saved "));
    }

    @Test
    void testGetAllBooks() throws Exception {
        ModelDto dto1 = new ModelDto();
        dto1.setBookName("Book A");

        ModelDto dto2 = new ModelDto();
        dto2.setBookName("Book B");

        Mockito.when(bookService.getData()).thenReturn(Arrays.asList(dto1, dto2));

        mockMvc.perform(get("/book/getAll"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].bookName").value("Book A"))
                .andExpect(jsonPath("$[1].bookName").value("Book B"));
    }
}

