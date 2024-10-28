package com.huweiming.patterns.adapter;

public class Mp3Player implements MediaPlayer {

    @Override
    public void play(String filename) {
        System.out.println("Playing MP3 file: " + filename);
    }

    @Override
    public String getSupportedFormat() {
        return "mp3";
    }
}
