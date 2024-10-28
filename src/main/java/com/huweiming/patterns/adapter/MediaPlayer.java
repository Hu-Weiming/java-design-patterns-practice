package com.huweiming.patterns.adapter;

public interface MediaPlayer {
    void play(String filename);
    String getSupportedFormat();
}
