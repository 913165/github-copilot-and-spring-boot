package com.citylibrary.model;

public abstract class LibraryItem {
    private final String title;
    private ItemStatus status = ItemStatus.AVAILABLE;

    public LibraryItem(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }

    public abstract int lateFee(int days);
}
