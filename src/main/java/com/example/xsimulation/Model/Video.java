package com.example.xsimulation.Model;

public class Video extends File{

    private DisplayQuality quality;
    private VideoFormat format;
    private int duration;

    public Video(String sourcePath, DisplayQuality quality, VideoFormat format, int duration) {
        super(sourcePath);
        this.quality = quality;
        this.format = format;
        this.duration = duration;
    }
}
