package com.example.xsimulation.Model;

public class Image extends File{

    private PictureFormat format;

    public Image(String sourcePath, PictureFormat format) {
        super(sourcePath);
        this.format = format;
    }
}
