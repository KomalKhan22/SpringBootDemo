package com.example.test;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSaveData() {
        // given
        ModelDto dto = new ModelDto();
        dto.setBookName("Spring Boot in Action");

        BookEntity entity = new BookEntity();
        entity.setBookName("Spring Boot in Action");

        when(bookRepository.save(any(BookEntity.class))).thenReturn(entity);

        // when
        String result = bookService.saveData(dto);

        // then
        assertEquals("successfully saved ", result);
        verify(bookRepository, times(1)).save(any(BookEntity.class));
    }

    @Test
    void testGetData() {
        // given
        BookEntity entity1 = new BookEntity();
        entity1.setBookName("Book A");

        BookEntity entity2 = new BookEntity();
        entity2.setBookName("Book B");

        when(bookRepository.findAll()).thenReturn(Arrays.asList(entity1, entity2));

        // when
        List<ModelDto> result = bookService.getData();

        // then
        assertEquals(2, result.size());
        assertEquals("Book A", result.get(0).getBookName());
        assertEquals("Book B", result.get(1).getBookName());
        verify(bookRepository, times(1)).findAll();
    }
}

