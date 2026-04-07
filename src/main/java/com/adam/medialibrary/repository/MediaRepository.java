package com.adam.medialibrary.repository;

import com.adam.medialibrary.model.MediaItem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MediaRepository {
    MediaItem save(MediaItem mediaItem);
    Optional<MediaItem> findById(UUID id);
    List<MediaItem> findAll();
    boolean deleteById(UUID id);
    boolean isEmpty();
    int count();
}
