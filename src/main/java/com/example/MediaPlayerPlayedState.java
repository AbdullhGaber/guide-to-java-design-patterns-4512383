package com.example;

public class MediaPlayerPlayedState implements MediaPlayerState {

  @Override
  public void pressButton(MediaPlayer player) {
    player.setState(new MediaPlayerPausedState());
    player.pause();
  }
}