package com.huweiming.patterns.decorator;

/**
 * Decorator that simulates compression of data.
 */
public class CompressionDecorator extends DataSourceDecorator {

    public CompressionDecorator(DataSource wrappee) {
        super(wrappee);
    }

    @Override
    public void writeData(String data) {
        System.out.println("Compressing data before write (original length: " + data.length() + ")");
        super.writeData(data);
    }

    @Override
    public String readData() {
        String data = super.readData();
        System.out.println("Decompressing data after read");
        return data;
    }
}
