package com.huweiming.patterns.proxy;

/**
 * Proxy pattern - lazy-loads the real image only when display() is called.
 */
public class ImageProxy implements Image {

    private final String filename;
    private RealImage realImage;

    public ImageProxy(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }
        realImage.display();
    }

    @Override
    public String getFilename() {
        return filename;
    }

    public boolean isLoaded() {
        return realImage != null;
    }
}
