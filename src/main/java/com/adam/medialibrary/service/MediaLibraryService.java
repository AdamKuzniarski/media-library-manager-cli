package com.adam.medialibrary.service;

import com.adam.medialibrary.model.MediaItem;
import com.adam.medialibrary.model.MediaStatus;
import com.adam.medialibrary.model.MediaType;
import com.adam.medialibrary.repository.MediaRepository;

import java.util.*;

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

        addMedia("Arcane", MediaType.SERIES, 2021, MediaStatus.PLANNED, new LinkedHashSet<>(Set.of("animation", "fantasy")));
    }
}
