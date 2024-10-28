package com.huweiming.patterns.adapter;

/**
 * Third-party VLC player with incompatible interface.
 */
public class VlcPlayer {

    public void playVlc(String filename) {
        System.out.println("Playing VLC file: " + filename);
    }

    public String getFormat() {
        return "vlc";
    }
}
