package c_DesignPatterns.Factory;

/**
 * Concrete implementation of Database for MongoDB.
 */
public class MongoDBDatabase implements Database {
    @Override
    public void connect() {
        System.out.println("Connected to MongoDB database");
    }
    
    @Override
    public void disconnect() {
        System.out.println("Disconnected from MongoDB database");
    }
    
    @Override
    public String executeQuery(String query) {
        return "MongoDB: Executed query - " + query;
    }
    
    @Override
    public String getType() {
        return "MongoDB";
    }
}

