package chepter5.thread.volatile1;

import static chepter5.util.MyLogger.*;
import static chepter5.util.ThreadUtils.*;

public class VolatileFlagMain {

    public static void main(String[] args) {

        MyTask task = new MyTask();
        Thread t = new Thread(task, "work");
        log("runFlag = " + task.runFlag);

        t.start();

        sleep(1000);
        log("runFlag를 false로 변경 시도");
        task.runFlag = false;
        log("runFlag = " + task.runFlag);
        log("main 종료");

    }

    static class MyTask implements Runnable {

        // boolean runFlag = true;
        volatile boolean runFlag = true; // 캐시 메모리 무시하고 메인 메모리 직접 연결(조회)

        @Override
        public void run() {
            log("task 시작");

            while (runFlag) {
                // runFlag가 false로 변하면 탈출
            }

            log("task 종료");
        }

    }
}
