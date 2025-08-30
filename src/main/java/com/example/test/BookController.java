package com.example.test;

import lombok.AllArgsConstructor;
import lombok.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")


public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    @PostMapping("/save")
    public String saveBooks( @RequestBody ModelDto dto) {
        return bookService.saveData(dto);
    }

    @GetMapping("/getAll")
    public List<ModelDto> getAllBooks() {
        return bookService.getData();
    }
}
