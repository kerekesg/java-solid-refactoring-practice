package com.cleancode.isp.refactored;

public class TestWorkers {

    public static void main(String[] args) {
        HumanWorker human = new HumanWorker();
        RobotWorker robot = new RobotWorker();

        // Both can work
        performWork(human);
        performWork(robot);

        System.out.println();

        // Only human can eat and sleep
        if (human instanceof Eatable) {
            ((Eatable) human).eat();
        }
        if (human instanceof Sleepable) {
            ((Sleepable) human).sleep();
        }
    }

    private static void performWork(Workable worker) {
        worker.work();
    }
}
