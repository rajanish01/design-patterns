package creational.singleton;

/**
 * DBConnection class to demonstrate Singleton pattern.
 */
public final class DBConnection {

    private final String connectionString;
    private static volatile DBConnection instance;

    private DBConnection(String connectionString) {
        this.connectionString = connectionString;
        System.out.println("Establishing database connection to: " + connectionString);
    }

    public static DBConnection getInstance(String connectionString) {
        if (instance == null) {
            synchronized (DBConnection.class) {
                if (instance == null) {
                    instance = new DBConnection(connectionString);
                }
            }
        }
        return instance;
    }

    public String getConnectionString() {
        return connectionString;
    }

}
