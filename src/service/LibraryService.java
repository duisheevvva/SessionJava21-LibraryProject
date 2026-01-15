package service;

import models.Library;

public interface LibraryService {
    //    CRUD
    void createLibrary(Library library);

    Library[] getAllLibrary();

    Library getLibraryById(long id);

    void updateLibrary(long id, Library newLibrary);

    void deleteLibrary(long id);

}
