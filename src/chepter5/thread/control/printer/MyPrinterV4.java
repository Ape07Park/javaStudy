package chepter5.thread.control.printer;

import static chepter5.util.MyLogger.*;

import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.ConcurrentLinkedDeque;

public class MyPrinterV4 {

    public static void main(String[] args) {

        Printer printer = new Printer();
        Thread printerThread = new Thread(printer, "printer");
        printerThread.start();

        Scanner userInput = new Scanner(System.in);

        while (true) {
            log("프린터할 문서를 입력하세요. 종료 (q): ");
            String input = userInput.nextLine();

            if (input.equals("q")) {
                printerThread.interrupt();
                break;
            }

            printer.addJob(input);

        }
    }

    static class Printer implements Runnable {
        Queue<String> jobQueue = new ConcurrentLinkedDeque<>(); // 여러 스레드가 접근하는 경우 동시성 방지 위해 ConcurrentLinkedDeque 사용

        @Override
        public void run() {

            while (!Thread.interrupted()) {

                if (jobQueue.isEmpty()) {
                    Thread.yield(); // 다른 쓰레드가 CPU 사용하게 양보
                    continue;
                }

                String job = jobQueue.poll();

                try {
                    log("출력 시작 " + job + ", 대기 문서: " + jobQueue);
                    Thread.sleep(3000);
                    log("출력 완료");
                } catch (InterruptedException e) {
                    log("인터럽트!");
                    break;
                }
            }

            log("프린터 종료");
        }

        public void addJob(String input) {
            jobQueue.offer(input);
        }

    }

}
