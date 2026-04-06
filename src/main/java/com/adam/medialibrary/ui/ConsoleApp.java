package com.adam.medialibrary.ui;

import com.adam.medialibrary.service.MediaLibraryService;


import java.util.Scanner;

public class ConsoleApp {

    private final Scanner scanner = new Scanner(System.in);
    private final MediaLibraryService libraryService = new MediaLibraryService();

    public void start() {
        boolean running = true;

        System.out.println("=== Media Library Manager CLI ===");

        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> addDemoData();
                case "2" -> addMedia();
                case "3" -> showAllMedia();
                case "4" -> searchByTitle();
                case "5" -> removeById();
                case "0" -> {
                    running = false;
                    System.out.println("Bye...");
                }
                default -> System.out.println("Invalid choice");
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1 - Add demo data");
        System.out.println("2 - Add media item");
        System.out.println("3 - Show all media");
        System.out.println("4 - Search by title");
        System.out.println("5 - Remove by ID");
        System.out.println("0 - Exit");
        System.out.println("Choose an option");

    }

}
