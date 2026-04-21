package com.practices.arrays;

public class Level2_UnitConverter {

    public static double kmToMiles(double km) {
        return km * 0.621371;
    }

    public static double milesToKm(double miles) {
        return miles * 1.60934;
    }

    public static double celsiusToF(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double fToC(double f) {
        return (f - 32) * 5 / 9;
    }

    public static void main(String[] args) {

        System.out.println("KM to Miles: " + kmToMiles(10));
        System.out.println("Miles to KM: " + milesToKm(5));
        System.out.println("C to F: " + celsiusToF(30));
        System.out.println("F to C: " + fToC(98));
    }
}