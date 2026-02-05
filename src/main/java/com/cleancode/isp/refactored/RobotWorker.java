package com.cleancode.isp.refactored;

public class RobotWorker implements Workable {

    @Override
    public void work() {
        System.out.println("Robot is working...");
    }

    // No need to implement eat() or sleep()!
}
