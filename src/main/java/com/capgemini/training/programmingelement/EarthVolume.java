package com.capgemini.training.programmingelement;

public class EarthVolume {
    public static void main(String[] args) {

        double radiusKm = 6378;
        double kilometersPerMile = 1.6;

        double volumeKm = (4.0 / 3.0) * Math.PI *
                radiusKm * radiusKm * radiusKm;

        double radiusMiles = radiusKm / kilometersPerMile;

        double volumeMiles = (4.0 / 3.0) * Math.PI *
                radiusMiles * radiusMiles * radiusMiles;

        System.out.println("The volume of Earth in cubic kilometers is " + volumeKm);
        System.out.println("The volume of Earth in cubic miles is " + volumeMiles);
    }
}