package com.pluralsight;

public class Gold extends FixedAsset {
    public double weight;
    public static double pricePerOunce = 3500;

    public Gold(double weight) {
        super("Gold");
        this.weight = weight;
    }

    @Override
    public double getValue() {
        return this.weight * pricePerOunce;
    }
}
