package com.cleancode.isp.violation;

public class RobotWorker implements Worker {

    @Override
    public void work() {
        System.out.println("Robot is working...");
    }

    @Override
    public void eat() {
        // Empty implementation - robots don't eat (Violation!)
    }

    @Override
    public void sleep() {
        // Empty implementation - robots don't sleep (Violation!)
    }
}
