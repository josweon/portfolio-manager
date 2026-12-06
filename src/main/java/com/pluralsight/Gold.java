package com.pluralsight;

public class Gold extends FixedAsset {
    public double weight;
    public static double pricePerOunce = 3500;

    public Gold(double weight) {
        super("Gold", weight * pricePerOunce);
        this.weight = weight;
    }


}
