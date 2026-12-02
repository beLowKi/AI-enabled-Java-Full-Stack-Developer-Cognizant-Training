package com.cts.sealing;

public final class Motorcycle extends Vehicle {
    private final int engineCc;

    public Motorcycle(String name, int engineCc) {
        super(name);
        this.engineCc = engineCc;
    }

    public int getEngineCc() {
        return engineCc;
    }

    @Override
    public String describe() {
        return "Motorcycle: " + getName() + " (" + engineCc + "cc)";
    }
}
