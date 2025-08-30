package com.example.test;



import java.util.List;

public class ModelDto {
    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public List<LocationsEntity> getLocations() {
        return locations;
    }

    public void setLocations(List<LocationsEntity> locations) {
        this.locations = locations;
    }

    private String bookName;
    private List<LocationsEntity> locations;
}
