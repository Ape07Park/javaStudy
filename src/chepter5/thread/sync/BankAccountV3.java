package chepter5.thread.sync;

import static chepter5.util.MyLogger.*;
import static chepter5.util.ThreadUtils.*;

public class BankAccountV3 implements BankAccount {

    private int balance;

    public BankAccountV3(int initialBalance) {
        this.balance = initialBalance;
    }

    @Override
    public boolean withdraw(int amount) {

        log("거래 시작: " + getClass().getSimpleName());

        // 잔고가 출금액 보다 적으면, 진행 X

        // lock을 얻기위해 this(내 인스턴스 주소) 주입
        synchronized (this) {

            log("[검증 시작] 출금액: " + amount + ", 잔액: " + balance); // balance를 다른 스레드가 값을 변경할 수도 있어서 안전하게 임계 영역에 포함

            if (balance < amount) {
                log("[검증 실패] 출금액: " + amount + ", 잔액: " + balance);
                return false;
            }

            // 잔고가 출금액 보다 많으면, 진행 O
            log("[검증 완료] 출금액: " + amount + ", 잔액: " + balance);
            sleep(1000); // 출금애 걸리는 시간으로 가정
            balance = balance - amount;

            log("[출금 완료] 출금액: " + amount + ", 잔액: " + balance);
        }
        // == 임계 영역 종료 ==

        log("거래 종료");

        return true;
    }

    @Override
    public synchronized int getBalance() {
        return balance;
    }
}
