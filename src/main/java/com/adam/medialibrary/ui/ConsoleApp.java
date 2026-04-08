package com.adam.medialibrary.ui;

import com.adam.medialibrary.model.LibraryStats;
import com.adam.medialibrary.model.MediaItem;
import com.adam.medialibrary.model.MediaStatus;
import com.adam.medialibrary.model.MediaType;
import com.adam.medialibrary.repository.InMemoryMediaRepository;
import com.adam.medialibrary.repository.MediaRepository;
import com.adam.medialibrary.service.MediaLibraryService;


import java.util.*;

public class ConsoleApp {

    private final Scanner scanner = new Scanner(System.in);
    private final MediaRepository mediaRepository = new InMemoryMediaRepository();
    private final MediaLibraryService libraryService = new MediaLibraryService(mediaRepository);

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
                case "6" -> showStatistics();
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
        System.out.println("6 - Show statistics");
        System.out.println("0 - Exit");
        System.out.println("Choose an option: ");

    }

    private void addDemoData() {
        libraryService.seedDemoData();
        System.out.println("Demo data has been added");
    }

    private void addMedia() {
        try {
            System.out.print("Title: ");
            String title = scanner.nextLine();

            MediaType type = readMediaType();

            System.out.print("Release year: ");
            int releaseYear = Integer.parseInt(scanner.nextLine());

            MediaStatus status = readMediaStatus();

            System.out.print("Tags (comma-separated, optional): ");
            String tagsInput = scanner.nextLine();
            Set<String> tags = parseTags(tagsInput);

            MediaItem item = libraryService.addMedia(title, type, releaseYear, status, tags);
            System.out.println("Added " + item.getId());
        } catch (NumberFormatException e){
            System.out.println("Release year must be a number");
        } catch (IllegalArgumentException e) {
            System.out.println("Could not add media: " + e.getMessage());
        }
    }

    private MediaType readMediaType() {
        System.out.println("Choose type:");
        for (MediaType type : MediaType.values()) {
            System.out.println("- " + type);
        }

        while (true) {
            System.out.print("Type: ");
            String input = scanner.nextLine().toUpperCase();

            try {
                return MediaType.valueOf(input);
            }catch (IllegalArgumentException e){
                System.out.println("Invalid type. Try again.");
            }
        }
    }
    private MediaStatus readMediaStatus() {
        System.out.println("Choose status:");
        for (MediaStatus status : MediaStatus.values()) {
            System.out.println("- " + status);
        }
        while (true) {
            System.out.print("Status: ");
            String input = scanner.nextLine().toUpperCase();

            try {
                return MediaStatus.valueOf(input);
            }catch (IllegalArgumentException e){
                System.out.println("Invalid status. Try again.");
            }
        }
    }

    private Set<String> parseTags(String input){
        Set<String> tags = new LinkedHashSet<>();

        if(input == null || input.isBlank()){
            return tags;
        }

        String[] parts = input.split(",");
        for (String part : parts) {
            String cleaned = part.trim();
            if(!cleaned.isBlank()){
                tags.add(cleaned.toLowerCase());
            }
        }
        return tags;
    }

    private void showAllMedia() {
        List<MediaItem> items  = libraryService.getAllMedia();

        if(items.isEmpty()){
            System.out.println("No media found");
            return;
        }

        System.out.println("--- All Media ---");
        for (MediaItem item : items) {
            System.out.println(item);
        }
    }

    private void searchByTitle() {
        System.out.println("Search query:");
        String query = scanner.nextLine();

        List<MediaItem> results = libraryService.searchByTitle(query);
        if(results.isEmpty()){
            System.out.println("No media found matching: " + query);
            return;
        }
        System.out.println("--- Results ---");
        for (MediaItem item : results) {
            System.out.println(item);
        }
    }
    private void removeById() {
        System.out.print("ID to remove: ");
        String input = scanner.nextLine().trim();

        try {
            UUID id = UUID.fromString(input);
            boolean removed = libraryService.removeById(id);

            if (removed) {
                System.out.println("Media removed.");
            } else {
                System.out.println("No media found for that ID.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid UUID format.");
        }
    }
    private void showStatistics() {
        LibraryStats stats = libraryService.calculateStats();

        System.out.println("--- Library Statistics ---");
        System.out.println("Total items" + stats.totalItems());
        System.out.println("Planned: " +  stats.plannedItems());
        System.out.println("In progress: " +  stats.inProgressItems());
        System.out.println("Completed: " +  stats.completedItems());
        System.out.println("Dropped: " +  stats.droppedItems());
    }

}
