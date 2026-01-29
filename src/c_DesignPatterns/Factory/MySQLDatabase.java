package c_DesignPatterns.Factory;

/**
 * Concrete implementation of Database for MySQL.
 */
public class MySQLDatabase implements Database {
    @Override
    public void connect() {
        System.out.println("Connected to MySQL database");
    }
    
    @Override
    public void disconnect() {
        System.out.println("Disconnected from MySQL database");
    }
    
    @Override
    public String executeQuery(String query) {
        return "MySQL: Executed query - " + query;
    }
    
    @Override
    public String getType() {
        return "MySQL";
    }
}

