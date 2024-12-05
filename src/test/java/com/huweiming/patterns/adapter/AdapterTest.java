package com.huweiming.patterns.adapter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdapterTest {

    @Test
    void adapterShouldExposeCorrectFormat() {
        VlcPlayer vlcPlayer = new VlcPlayer();
        MediaPlayer adapter = new VlcPlayerAdapter(vlcPlayer);
        assertEquals("vlc", adapter.getSupportedFormat());
    }

    @Test
    void mp3PlayerShouldWork() {
        MediaPlayer player = new Mp3Player();
        assertEquals("mp3", player.getSupportedFormat());
        player.play("song.mp3"); // Should not throw
    }
}
