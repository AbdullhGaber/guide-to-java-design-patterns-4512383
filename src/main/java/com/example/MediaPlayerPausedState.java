package com.example;

public class MediaPlayerPausedState implements MediaPlayerState {

    @Override
  public void pressButton(MediaPlayer player) {
    player.setState(new MediaPlayerPlayedState());
    player.play();
  }
}