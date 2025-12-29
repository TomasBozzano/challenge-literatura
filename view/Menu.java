package com.libreria_alure.challenge_literatura.view;

import com.libreria_alure.challenge_literatura.model.Book;
import com.libreria_alure.challenge_literatura.model.Result;
import com.libreria_alure.challenge_literatura.service.DataConverter;
import com.libreria_alure.challenge_literatura.service.ServiceAPIConsumer;

import java.util.List;
import java.util.Scanner;

public class Menu {
    private static final String BASE_URL = "https://gutendex.com/books/";
    private ServiceAPIConsumer serviceAPIConsumer = new ServiceAPIConsumer();
    private DataConverter dataConverter = new DataConverter();
    private Scanner scanner = new Scanner(System.in);
    private String jsonResponse;
    private String url;

    public void displayMainMenu() {
        String menu = "\n=== Menú Principal ===\n" +
                "1. Buscar libro por titulo\n" +
                "2. Listar todos los libros\n" +
                "3. Buscar libro por autor\n" +
                "4. Salir\n" +
                "Seleccione una opción: ";
        System.out.println(menu);
    }

    public void run() {
        displayMainMenu();
        int option = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea

        switch (option) {
            case 1:
                System.out.print("Ingrese el nombre del libro: ");
                String title = scanner.nextLine();
                findBooksByTitle(title);
                break;
            case 2:
                getBooks();
                break;
            default:
                System.out.println("Opción no válida. Por favor, intente de nuevo.");
                break;
        }
    }

    //Listar todos los libros
    public void getBooks(){
        url = BASE_URL;
        jsonResponse = serviceAPIConsumer.getDataAPI(url);
        List<Result> dataResultBook = dataConverter.getDataList(jsonResponse, Result.class);
        dataResultBook.forEach(result -> result.listBooks().forEach(System.out::println));
    }

    //Buscar libro por título
    public void findBooksByTitle(String titleName) {
        url = BASE_URL + "?search=" + titleName.replace(" ", "+");
        jsonResponse = serviceAPIConsumer.getDataAPI(url);
        Book book = saveBookData(titleName);
        System.out.println(book != null ? book : "No se encontró el libro con el título proporcionado.");
    }

    //Guardar datos del libro buscado
    public Book saveBookData(String titleName) {
        Result dataResultBook = dataConverter.getData(jsonResponse, Result.class);
        return dataResultBook.listBooks().stream().filter(
                book -> book.title().toUpperCase().contains(titleName.toUpperCase())
        ).findFirst().orElse(null);
    }
}