package com.adam.medialibrary.model;

public record LibraryStats(
        int totalItems,
        int plannedItems,
        int inProgressItems,
        int completedItems,
        int droppedItems
) {
}
