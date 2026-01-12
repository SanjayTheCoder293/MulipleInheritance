// Capability 1: Power Control
package com.abstractionusingabstract;

interface Powerable {
    void powerOn();
    void powerOff();
}

// Capability 2: Security/Detection
interface Detectable {
    void detectMotion();
}

// The Project Class: A Smart Camera implements both capabilities
class SmartCamera implements Powerable, Detectable {
    
    @Override
    public void powerOn() {
        System.out.println("Camera: System booting up... Lens opening.");
    }

    @Override
    public void powerOff() {
        System.out.println("Camera: Shutting down... Saving footage.");
    }

    @Override
    public void detectMotion() {
        System.out.println("Camera: Alert! Motion detected in the hallway.");
    }
}

public class SmartHomeCamera {
    public static void main(String[] args) {
        SmartCamera livingRoomCam = new SmartCamera();
        
        livingRoomCam.powerOn();
        livingRoomCam.detectMotion();
        livingRoomCam.powerOff();
    }
}