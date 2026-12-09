package chepter5.thread.control.yield;

import static chepter5.util.ThreadUtils.*;

import chepter5.thread.start.HelloRunnable;

public class YieldMain {
    
    static final int THREAD_COUNT = 1000;

    public static void main(String[] args) {

        for (int i = 0; i < THREAD_COUNT; i++) {

            Thread thread = new Thread(new MyRunnable());
            thread.start();
            
        }
    }

    static class MyRunnable implements Runnable {

        @Override
        public void run() {
            for (int i = 0; i < 10; i++) {
                System.out.println(Thread.currentThread().getName() + " - " + i);

                // 1. empty
                // sleep(1); // 2. sleep
                Thread.yield(); // 3. yield : 다른 스레드에게 넘기고 자기는 스케줄링으로

            }
        }
    }
}
