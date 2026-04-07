package com.adam.medialibrary.repository;

import com.adam.medialibrary.model.MediaItem;

import java.util.*;

public class InMemoryMediaRepository implements MediaRepository {

    private final Map<UUID, MediaItem> itemsById = new LinkedHashMap<>();

    @Override
    public MediaItem save(MediaItem mediaItem) {
   itemsById.put(mediaItem.getId(), mediaItem);
        return mediaItem;
    }

    @Override
    public Optional<MediaItem> findById(UUID id) {
        return Optional.ofNullable(itemsById.get(id));
    }

    @Override
    public List<MediaItem> findAll() {
        return new ArrayList<>(itemsById.values());
    }

    @Override
    public boolean deleteById(UUID id) {
        return itemsById.remove(id) != null;
    }

    @Override
    public boolean isEmpty() {
        return itemsById.isEmpty();
    }

    @Override
    public int count() {
        return itemsById.size();
    }
}
