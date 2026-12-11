package com.example.xsimulation.Model;

public enum DisplayQuality {
    NORMAL(360), HD(720), FULLHD(1080);
    private int quality;

    DisplayQuality(int quality) {
        this.quality = quality;
    }

    public int getQuality(){
        return this.quality;
    }
}
