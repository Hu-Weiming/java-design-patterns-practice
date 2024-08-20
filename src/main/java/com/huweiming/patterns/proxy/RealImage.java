package com.huweiming.patterns.proxy;

/**
 * Heavy object that is expensive to create (simulates loading from disk).
 */
public class RealImage implements Image {

    private final String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Loading image from disk: " + filename);
    }

    @Override
    public void display() {
        System.out.println("Displaying image: " + filename);
    }

    @Override
    public String getFilename() {
        return filename;
    }
}
