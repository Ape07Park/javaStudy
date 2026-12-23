package chepter6.io.start;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class StreamStartMain1 {

    public static void main(String[] args) throws IOException {

        FileOutputStream fos = new FileOutputStream("temp/hello.dat"); // 자바 밖으로 보내기, 파일 없으면 생성함(쓰기 작업), 파일 있으면 지우고 자기 거 기입
        fos.write(65);
        fos.write(66);
        fos.write(67);
        fos.close(); // 자바 외부 자원 사용 종료 시 항상 close 해야함

        FileInputStream fis = new FileInputStream("temp/hello.dat"); // 자바 밖에서 가져오기
        System.out.println(fis.read()); // 1byte 씩 읽기
        System.out.println(fis.read());
        System.out.println(fis.read());
        System.out.println(fis.read()); // -1 은 읽을 거 없다는 의미
        fos.close(); // 자바 외부 자원 사용 종료 시 항상 close 해야함

    }
}
