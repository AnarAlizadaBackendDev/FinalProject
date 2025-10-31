package org.example.service;

public class Road {
    private String name;
    private int lanes;
    private int congestionLevel; // 0-100

    public Road(String name, int lanes) {
        this.name = name;
        this.lanes = lanes;
        this.congestionLevel = 0;
    }

    public void increaseCongestion(int value) {
        congestionLevel += value;
        if (congestionLevel > 100) congestionLevel = 100;
    }

    public void decreaseCongestion(int value) {
        congestionLevel -= value;
        if (congestionLevel < 0) congestionLevel = 0;
    }

    public int getCongestionLevel() {
        return congestionLevel;
    }

    public String getName() {
        return name;
    }
}
