package com.attendance;

public class Person {
    private String name;
    private String id;
    private String type; // "employee" or "student"

    public Person(String name, String id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }
}