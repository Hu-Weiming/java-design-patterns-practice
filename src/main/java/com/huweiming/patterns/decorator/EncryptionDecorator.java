package com.huweiming.patterns.decorator;

import java.util.Base64;

/**
 * Decorator that adds Base64 encryption to data operations.
 */
public class EncryptionDecorator extends DataSourceDecorator {

    public EncryptionDecorator(DataSource wrappee) {
        super(wrappee);
    }

    @Override
    public void writeData(String data) {
        String encrypted = Base64.getEncoder().encodeToString(data.getBytes());
        System.out.println("Encrypting data before write");
        super.writeData(encrypted);
    }

    @Override
    public String readData() {
        String data = super.readData();
        System.out.println("Decrypting data after read");
        return new String(Base64.getDecoder().decode(data));
    }
}
