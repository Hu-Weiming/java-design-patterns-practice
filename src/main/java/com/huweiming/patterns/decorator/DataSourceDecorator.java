package com.huweiming.patterns.decorator;

/**
 * Base decorator that delegates to the wrapped data source.
 */
public abstract class DataSourceDecorator implements DataSource {

    protected final DataSource wrappee;

    public DataSourceDecorator(DataSource wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void writeData(String data) {
        wrappee.writeData(data);
    }

    @Override
    public String readData() {
        return wrappee.readData();
    }
}
