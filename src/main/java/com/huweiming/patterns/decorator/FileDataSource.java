package com.huweiming.patterns.decorator;

public class FileDataSource implements DataSource {

    private String data = "";
    private final String filename;

    public FileDataSource(String filename) {
        this.filename = filename;
    }

    @Override
    public void writeData(String data) {
        this.data = data;
        System.out.println("Writing data to " + filename);
    }

    @Override
    public String readData() {
        System.out.println("Reading data from " + filename);
        return data;
    }

    public String getFilename() {
        return filename;
    }
}
