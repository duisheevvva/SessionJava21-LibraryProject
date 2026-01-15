import models.Library;
import service.LibraryService;
import service.serviceImpl.LibraryServiceImpl;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        LibraryService libraryService = new LibraryServiceImpl();

        boolean isTrue = true;
        while (isTrue){
            System.out.println("""
                1. create Library
                2. get all Library
                3. get by id
                4. update Library
                5. delete Library
                6. Exit
                """);
            System.out.println("Choose command: ");
            int choice = new Scanner(System.in).nextInt();
            switch (choice) {
                case 1: {
//                жаны обьект туздук
                    Library library = new Library();
//                обьект толтурдук
                    System.out.println("Write id: ");
                    library.setId(new Scanner(System.in).nextLong());
                    System.out.println("Write name: ");
                    library.setName(new Scanner(System.in).nextLine());
                    System.out.println("Write address: ");
                    library.setAddress(new Scanner(System.in).nextLine());
                    System.out.println("Write foundation date: ");
                    library.setFoundationDate(LocalDate.parse(new Scanner(System.in).nextLine()));
//                методун параметрине жаны тузулгон обьекти салып бердик, дальше ал обьекти базага сактайт
                    libraryService.createLibrary(library);
                }break;
                case 2: {
                    System.out.println(Arrays.toString(libraryService.getAllLibrary()));
                }break;
                case 3:{
                    System.out.println("Izdesh kerek bolgon id jaz:");
                    System.out.println(libraryService.getLibraryById(new Scanner(System.in).nextLong()));
                }break;
                case 6: {
                    isTrue = false;
                }
            }
        }


    }
}