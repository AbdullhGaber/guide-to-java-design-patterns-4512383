package com.example;

public abstract class LightOperation{
  protected final Light light;

  LightOperation(Light light){this.light = light;}

  public abstract void execute();
}