package com.adam.medialibrary.service;

import com.adam.medialibrary.model.LibraryStats;
import com.adam.medialibrary.model.MediaItem;
import com.adam.medialibrary.model.MediaStatus;
import com.adam.medialibrary.model.MediaType;
import com.adam.medialibrary.repository.MediaRepository;

import java.util.*;

import static com.adam.medialibrary.model.MediaStatus.*;

public class MediaLibraryService {

    private final MediaRepository mediaRepository;

    public MediaLibraryService(MediaRepository mediaRepository) {
        this.mediaRepository = mediaRepository;
    }

    public MediaItem addMedia(String title, MediaType type, int releaseYear, MediaStatus status, Set<String> tags) {
        MediaItem item = new MediaItem(title, type, releaseYear, status, tags);
   //     itemsById.put(item.getId(), item);
        mediaRepository.save(item);
        return item;
    }

    public List<MediaItem> getAllMedia() {
        //return new ArrayList<>(itemsById.values());
        return mediaRepository.findAll();
    }

    public Optional<MediaItem> findById(UUID id) {
        //return Optional.ofNullable(itemsById.get(id));
        return mediaRepository.findById(id);
    }

    public List<MediaItem> searchByTitle(String query) {
        List<MediaItem> results = new ArrayList<>();

        for (MediaItem item : mediaRepository.findAll()) {
            if (item.matchesTitle(query)) {
                results.add(item);
            }
        }
        return results;
    }

    public boolean removeById(UUID id) {
        //return itemsById.remove(id) != null;
        return mediaRepository.deleteById(id);
    }

    public boolean isEmpty() {
        return mediaRepository.isEmpty();
    }

    public int size() {
        return mediaRepository.count();
    }

    public void seedDemoData() {
        if (!mediaRepository.isEmpty()) {
            return;
        }

        addMedia("The Witcher 3", MediaType.GAME, 2015, MediaStatus.COMPLETED, new LinkedHashSet<>(Set.of("rpg", "fantasy")));

        addMedia("Dune", MediaType.BOOK, 1965, MediaStatus.IN_PROGRESS, new LinkedHashSet<>(Set.of("sci-fi", "classic")));

        addMedia("Interstellar", MediaType.MOVIE, 2014, MediaStatus.COMPLETED, new LinkedHashSet<>(Set.of("space", "drama")));

        addMedia("Arcane", MediaType.SERIES, 2021, PLANNED, new LinkedHashSet<>(Set.of("animation", "fantasy")));
    }

    public LibraryStats calculateStats() {
        List<MediaItem> items = mediaRepository.findAll();

        int totalItems = items.size();
        int plannedItems = 0;
        int inProgressItems = 0;
        int completedItems = 0;
        int droppedItems = 0;

        for(MediaItem item : items) {
            switch (item.getStatus()) {
                case PLANNED -> plannedItems++;
                case IN_PROGRESS -> inProgressItems++;
                case COMPLETED -> completedItems++;
                case DROPPED -> droppedItems++;
            }
        }
        return new LibraryStats(
                totalItems, plannedItems, inProgressItems, completedItems, droppedItems
        );
    }
}
