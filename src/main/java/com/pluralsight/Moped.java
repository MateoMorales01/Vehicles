package com.pluralsight;

import java.util.ArrayList;

public class Moped  extends Vehicle {
    private boolean hasKickStand;

    public Moped(){

    }

    public Moped(String color, int numberOfPassengers, int cargoCapacity, double fuelCapacity, ArrayList<Wheel> wheels, boolean hasKickStand) {
        super(color, numberOfPassengers, cargoCapacity, fuelCapacity, wheels);
        this.hasKickStand = hasKickStand;
    }
}
