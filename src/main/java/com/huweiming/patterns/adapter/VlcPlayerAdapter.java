package com.huweiming.patterns.adapter;

/**
 * Adapter pattern - adapts VlcPlayer to the MediaPlayer interface.
 */
public class VlcPlayerAdapter implements MediaPlayer {

    private final VlcPlayer vlcPlayer;

    public VlcPlayerAdapter(VlcPlayer vlcPlayer) {
        this.vlcPlayer = vlcPlayer;
    }

    @Override
    public void play(String filename) {
        vlcPlayer.playVlc(filename);
    }

    @Override
    public String getSupportedFormat() {
        return vlcPlayer.getFormat();
    }
}
