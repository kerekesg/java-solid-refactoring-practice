package com.cleancode.isp.violation;

public class TestWorkers {

    public static void main(String[] args) {
        Worker human = new HumanWorker();
        Worker robot = new RobotWorker();

        human.work();
        human.eat();
        human.sleep();

        System.out.println();

        robot.work();
        robot.eat();  // Empty implementation!
        robot.sleep();  // Empty implementation!
    }
}
