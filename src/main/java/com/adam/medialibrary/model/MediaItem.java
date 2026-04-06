package com.adam.medialibrary.model;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class MediaItem {

    private final UUID id;
    private final String title;
    private final MediaType type;
    private final int releaseYear;
    private MediaStatus status;
    private final Set<String> tags;

    public MediaItem(String title, MediaType type, int releaseYear, MediaStatus status, Set<String> tags) {
        if(title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank");
        }

        this.id = UUID.randomUUID();
        this.title = title;
        this.type = Objects.requireNonNull(type,"Type cannot be null");
        this.releaseYear = releaseYear;
        this.status = Objects.requireNonNull(status, "Status must not be null");
        this.tags = new LinkedHashSet<>();

        if(tags != null) {
            for(String tag : tags) {
                if(tag != null && !tag.isBlank()) {
                    this.tags.add(tag);
                }
            }
        }
    }
    public UUID getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public MediaType getType(){
        return type;
    }
    public int getReleaseYear(){
        return releaseYear;
    }
    public MediaStatus getStatus(){
        return status;
    }

    public void setStatus(MediaStatus status){
        this.status = Objects.requireNonNull(status, "Status must not be null");
    }

    public Set<String> getTags(){
        return Set.copyOf(tags);
    }

    public boolean matchesTitle(String query){
        if(query == null || query.isBlank()) {
            return false;
        }
        return title.toLowerCase().contains(query.toLowerCase());
    }

    @Override
    public String toString() {
        return "MediaItem{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", type=" + type +
                ", releaseYear=" + releaseYear +
                ", status=" + status +
                ", tags=" + tags +
                '}';
    }
}
