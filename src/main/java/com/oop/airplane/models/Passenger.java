package com.oop.airplane.models;

public class Passenger {
    private final String name;
    private final int age;

    public Passenger(String name, int age) {
        this.name = name;
        this.age = Math.max(0, age);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}