package com.huweiming.patterns.singleton;

/**
 * Singleton pattern implementation using double-checked locking.
 * Simulates a database connection pool that should only be instantiated once.
 */
public class DatabaseConnection {

    private static volatile DatabaseConnection instance;
    private final String connectionUrl;
    private boolean connected;

    private DatabaseConnection(String connectionUrl) {
        this.connectionUrl = connectionUrl;
        this.connected = false;
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection("jdbc:mysql://localhost:3306/mydb");
                }
            }
        }
        return instance;
    }

    public void connect() {
        if (!connected) {
            System.out.println("Connecting to " + connectionUrl);
            connected = true;
        }
    }

    public void disconnect() {
        if (connected) {
            System.out.println("Disconnecting from " + connectionUrl);
            connected = false;
        }
    }

    public boolean isConnected() {
        return connected;
    }

    public String getConnectionUrl() {
        return connectionUrl;
    }

    // For testing purposes - reset the singleton
    static void resetInstance() {
        instance = null;
    }
}
