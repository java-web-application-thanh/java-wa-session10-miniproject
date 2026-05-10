package com.re.minipj.model;

public class LabItem {
    private final Long id;
    private final String name;
    private final ItemType type;
    private final String imageUrl;
    private final int availableQuantity;
    private final String location;

    public LabItem(Long id, String name, ItemType type, String imageUrl, int availableQuantity, String location) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.imageUrl = imageUrl;
        this.availableQuantity = availableQuantity;
        this.location = location;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ItemType getType() {
        return type;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public String getLocation() {
        return location;
    }

    public boolean isLab() {
        return type == ItemType.LAB;
    }
}
