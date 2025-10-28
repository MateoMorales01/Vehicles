package com.pluralsight;

import java.util.ArrayList;

public class Vehicle {
private String color;
private int numberOfPassengers;
private int cargoCapacity;
private double fuelCapacity;
private  ArrayList<Wheel> wheels = new ArrayList<>();

    public Vehicle(String color, int numberOfPassengers, int cargoCapacity, double fuelCapacity, ArrayList<Wheel> wheels) {
        this.color = color;
        this.numberOfPassengers = numberOfPassengers;
        this.cargoCapacity = cargoCapacity;
        this.fuelCapacity = fuelCapacity;
        this.wheels = wheels;
    }

    public Vehicle(){
        System.out.println("I'm in the vehicle constructor");
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setNumberOfPassengers(int numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }

    public void setCargoCapacity(int cargoCapacity) {
        this.cargoCapacity = cargoCapacity;
    }

    public void setFuelCapacity(double fuelCapacity) {
        this.fuelCapacity = fuelCapacity;
    }

    public String getColor() {
        return color;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    public int getCargoCapacity() {
        return cargoCapacity;
    }

    public double getFuelCapacity() {
        return fuelCapacity;
    }

    public ArrayList<Integer> getWheels() {
        return wheels;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "color='" + color + '\'' +
                ", numberOfPassengers=" + numberOfPassengers +
                ", cargoCapacity=" + cargoCapacity +
                ", fuelCapacity=" + fuelCapacity +
                ", wheels=" + wheels +
                '}';
    }
}
