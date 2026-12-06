package com.pluralsight;

public abstract class FixedAsset implements Valuable {
    protected String name;
    protected double marketValue;


    public FixedAsset(String name) {
        this.name = name;
    }

    public FixedAsset(String name, double value) {
        this.marketValue = value;
        this.name = name;
    }

    public abstract double getValue();
}
