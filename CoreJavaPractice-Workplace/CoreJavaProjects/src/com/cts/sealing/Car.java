package com.cts.sealing;

public final class Car extends Vehicle {
    private final int doors;

    public Car(String name, int doors) {
        super(name);
        this.doors = doors;
    }

    public int getDoors() {
        return doors;
    }

    @Override
    public String describe() {
        return "Car: " + getName() + " (" + doors + " doors)";
    }
}
