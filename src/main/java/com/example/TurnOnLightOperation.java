package com.example;

public class TurnOnLightOperation extends LightOperation{
  
  TurnOnLightOperation(Light light){super(light);}
  
  @Override
  public void execute() {
     light.turnOnLight();
  }
  
}