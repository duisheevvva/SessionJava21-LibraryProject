package service;

import models.Book;

public interface BookService {
//    CRUD
    void addBookToLibrary(long libraryId, Book book);
}
