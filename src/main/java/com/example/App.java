package com.example;

public class App {

    public static void main(String[] args) {
        var light = new Light();
        var lightExecutor = new LightOperationExecutor();

        var turnOnLightOperation = new TurnOnLightOperation(light);
        var turnOffLightOperation = new TurnOffLightOperation(light);

        light.isOn();
        lightExecutor.queueOperation(turnOnLightOperation);
        lightExecutor.queueOperation(turnOffLightOperation);
        lightExecutor.queueOperation(turnOnLightOperation);
        lightExecutor.checkout();
        
        light.isOn();
    }

}
