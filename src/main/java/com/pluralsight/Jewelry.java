package com.pluralsight;

public class Jewelry extends FixedAsset {
    public static double priceKarat = 10_000;

    public Jewelry(String name, double karat) {
        super(name, karat);
    }

    @Override
    public double getValue() {
        return Jewelry.priceKarat * this.marketValue;
    }
}
