package com.example;

public class TurnOffLightOperation extends LightOperation{
  
  TurnOffLightOperation(Light light){super(light);}
  
  @Override
  public void execute() {
     light.turnOffLight();
  }
  
}