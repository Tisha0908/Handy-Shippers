package com.example.handyshipping;

public class ResidentialData {
    private String type;
    private int bhk;

    public ResidentialData() {
        // Default constructor required for Firebase
    }

    public ResidentialData(String type, int bhk) {
        this.type = type;
        this.bhk = bhk;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getBhk() {
        return bhk;
    }

    public void setBhk(int bhk) {
        this.bhk = bhk;
    }
}

