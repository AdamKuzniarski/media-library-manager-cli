package com.adam.medialibrary.repository;

import com.adam.medialibrary.model.MediaItem;

import java.util.*;

public class InMemoryMediaRepository implements MediaRepository {

    @Override
    public MediaItem save(MediaItem mediaItem) {
        return null;
    }

    @Override
    public Optional<MediaItem> findById(UUID id) {
        return Optional.empty();
    }

    @Override
    public List<MediaItem> findAll() {
        return List.of();
    }

    @Override
    public boolean deleteById(UUID id) {
        return false;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public int count() {
        return 0;
    }
}
