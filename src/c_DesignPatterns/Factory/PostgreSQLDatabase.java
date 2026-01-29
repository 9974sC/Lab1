package c_DesignPatterns.Factory;

/**
 * Concrete implementation of Database for PostgreSQL.
 */
public class PostgreSQLDatabase implements Database {
    @Override
    public void connect() {
        System.out.println("Connected to PostgreSQL database");
    }
    
    @Override
    public void disconnect() {
        System.out.println("Disconnected from PostgreSQL database");
    }
    
    @Override
    public String executeQuery(String query) {
        return "PostgreSQL: Executed query - " + query;
    }
    
    @Override
    public String getType() {
        return "PostgreSQL";
    }
}

