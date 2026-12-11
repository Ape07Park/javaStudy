package chepter5.thread.volatile1;

import static chepter5.util.MyLogger.*;
import static chepter5.util.ThreadUtils.*;

public class VolatileCountMain {

    public static void main(String[] args) {

        MyTask task = new MyTask();
        Thread t = new Thread(task, "work");
        t.start();

        sleep(1000);

        task.flag = false;
        log("flag = " + task.flag + ", count = " + task.count + " in main");

    }

    static class MyTask implements Runnable {

        // boolean flag = true;
        // long count;

        volatile boolean flag = true;
        volatile long count;

        @Override
        public void run() {

            while (flag) {
                count++;

                // 1억번에 한번씩 출력
                if (count % 100_000_000 == 0) {
                    log("flag = " + flag + ", count = " + count + " in while()"); // 12억 찍고 뭔가를 출력하면 컨텍스트 스위칭 발생함. 그래서 main에 있는 거 캐시에 반영됨
                }

            }
            log("flag = " + flag + ", count = " + count + " 종료)");

        }
    }
}
