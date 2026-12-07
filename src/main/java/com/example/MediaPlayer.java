package com.example;

public class MediaPlayer {
    private MediaPlayerState playerState;

    public MediaPlayer() {
        this.playerState = new MediaPlayerPausedState();
    }

    public void pressButton() {
        playerState.pressButton(this);

    }

    public void setState(MediaPlayerState state){
        this.playerState = state;
    }

    public void play(){
        System.out.println("Playing");
        System.out.println("Displaying pause icon");
    }

    public void pause(){
        System.out.println("Paused");
        System.out.println("Displaying play icon");
    }
}
