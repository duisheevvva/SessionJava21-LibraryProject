package service.serviceImpl;

import models.Library;
import service.LibraryService;

public class LibraryServiceImpl implements LibraryService {
    //    BAZA
    Library[] libraries = new Library[3];
    int count = 0;

    @Override
    public void createLibrary(Library library) {
        libraries[count++] = library;
    }

    @Override
    public Library[] getAllLibrary() {
        return libraries;
    }

    @Override
    public Library getLibraryById(long id) {
        try {
            if (id < 0 || id == 0){
                throw new RuntimeException("Id ters san bolboshu kerek jana 0 go barabar bolbodhu kerek");
            }
            for (Library library :libraries){
                if (library.getId() == id){
                    return library;
                }else {
                    throw new NullPointerException("Myndai id menen library bazada jok");
                }
            }
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public void updateLibrary(long id, Library newLibrary) {

    }

    @Override
    public void deleteLibrary(long id) {

    }
}
