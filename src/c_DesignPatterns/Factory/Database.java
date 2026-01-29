package c_DesignPatterns.Factory;

/**
 * Database interface that defines common operations for all database implementations.
 * This allows DataAnalyticsEngine to work with any database type in a database-agnostic way.
 */
public interface Database {
    /**
     * Connect to the database
     */
    void connect();
    
    /**
     * Disconnect from the database
     */
    void disconnect();
    
    /**
     * Execute a query on the database
     * @param query The query string to execute
     * @return Result of the query execution
     */
    String executeQuery(String query);
    
    /**
     * Get the type of database
     * @return Database type name
     */
    String getType();
}

