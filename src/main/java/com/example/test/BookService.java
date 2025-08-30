package com.example.test;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    private final BookRepository bookRepository;
    //private static LocationRepository locationRepository;

    @Autowired
    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public String saveData(ModelDto dto) {
        BookEntity bookEntity = new BookEntity();
        bookEntity.setBookName(dto.getBookName());
        bookEntity.setLocations(dto.getLocations());
        bookRepository.save(bookEntity);
        return "successfully saved ";
    }


    public List<ModelDto> getData() {
        return bookRepository.findAll().stream().map(this::buildDto).collect(Collectors.toList());
    }

    private ModelDto buildDto(BookEntity entity) {
        ModelDto dto = new ModelDto();
        dto.setBookName(entity.getBookName());
        dto.setLocations(entity.getLocations());
        return dto;

    }
}
