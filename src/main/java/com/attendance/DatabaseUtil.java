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
            System.out.println("✅ MongoDB client initialized successfully!");
            System.out.println("   Database: " + DATABASE_NAME);
            if (CONNECTION_STRING.contains("mongodb+srv")) {
                System.out.println("   Connected to: MongoDB Atlas (Cloud)");
            } else {
                System.out.println("   Connected to: Local MongoDB");
            }
        } catch (Exception e) {
            System.err.println("❌ Failed to initialize MongoDB client!");
            System.err.println("   Check your MONGO_URI environment variable or ensure MongoDB is running locally.");
            System.err.println("   MongoDB Atlas URI format: mongodb+srv://username:password@cluster.mongodb.net/");
            System.err.println("   Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static String initConnectionString() {
        // Priority 1: Check for MongoDB Atlas URI
        String uri = System.getenv("MONGO_URI");
        if (uri != null && !uri.isBlank()) {
            System.out.println("Using MONGO_URI from environment variables");
            return uri;
        }
        
        // Priority 2: Build from components
        System.out.println("Building MongoDB connection from environment variables...");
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
            throw new IllegalStateException(
                "❌ MongoDB is not available!\n" +
                "To connect to MongoDB Atlas:\n" +
                "  1. Set environment variable: MONGO_URI=mongodb+srv://username:password@cluster.mongodb.net/\n" +
                "  2. Restart the application\n\n" +
                "To use local MongoDB:\n" +
                "  1. Ensure MongoDB is running on localhost:27017\n" +
                "  2. Or set: MONGO_HOST, MONGO_PORT, MONGO_USER, MONGO_PASS"
            );
        }
        return mongoClient.getDatabase(DATABASE_NAME);
    }

    public static void closeConnection() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("MongoDB connection closed");
        }
    }
}