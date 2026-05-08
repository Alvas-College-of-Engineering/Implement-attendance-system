package com.attendance;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class DatabaseUtil {
    private static final String DATABASE_NAME = getEnv("MONGO_DB", "attendance_db");
    private static final String CONNECTION_STRING = initConnectionString();
    private static MongoClient mongoClient;
    private static boolean mongoInitialized = false;

    static {
        try {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            mongoInitialized = true;
            System.out.println("MongoDB client initialized with URI: " + CONNECTION_STRING);
        } catch (Exception e) {
            System.err.println("Failed to initialize MongoDB client with URI: " + CONNECTION_STRING);
            e.printStackTrace();
        }
    }

    private static String initConnectionString() {
        String uri = System.getenv("MONGO_URI");
        if (uri != null && !uri.isBlank()) {
            return uri;
        }
        return buildConnectionString();
    }

    private static String buildConnectionString() {
        String host = getEnv("MONGO_HOST", "localhost");
        String port = getEnv("MONGO_PORT", "27017");
        String user = System.getenv("MONGO_USER");
        String pass = System.getenv("MONGO_PASS");

        if (user != null && !user.isBlank() && pass != null && !pass.isBlank()) {
            return String.format("mongodb://%s:%s@%s:%s", user, pass, host, port);
        }

        return String.format("mongodb://%s:%s", host, port);
    }

    private static String getEnv(String name, String defaultValue) {
        String value = System.getenv(name);
        return value != null && !value.isBlank() ? value : defaultValue;
    }

    public static boolean isMongoAvailable() {
        return mongoInitialized && mongoClient != null;
    }

    public static MongoDatabase getDatabase() {
        if (!isMongoAvailable()) {
            throw new IllegalStateException("MongoDB client is not available. Check your MONGO_URI or MongoDB service.");
        }
        return mongoClient.getDatabase(DATABASE_NAME);
    }

    public static void closeConnection() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}