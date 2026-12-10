package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Portfolio {
    private String name;
    private String owner;
    private List<Valuable> assets = new ArrayList<>();

    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
    }

    public void add(Valuable asset) {
        this.assets.add(asset);
    }

    public double getValue() {
        double totalValue = 0;
        for (Valuable v : assets) {
            totalValue += v.getValue();
        }
        return totalValue;
    }

    public Valuable getMostValuable() {
        Valuable highestValued = null;
        double valueOfHighest = Double.MIN_VALUE;

        for (Valuable v : assets) {
            if (v.getValue() > valueOfHighest) {
                highestValued = v;
            }
        }
        return highestValued;
    }

    public Valuable getLeastValuable() {
        Valuable leastValued = null;
        double valueOfLowest = Double.MAX_VALUE;

        for (Valuable v : assets) {
            if (v.getValue() < valueOfLowest) {
                leastValued = v;
            }
        }
        return leastValued;
    }
}
