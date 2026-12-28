package chepter6.io.start;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class StreamStartMain4 {

    public static void main(String[] args) throws IOException {

        FileOutputStream fos = new FileOutputStream(
            "temp/hello.dat"); // 자바 밖으로 보내기, 파일 없으면 생성함(쓰기 작업), 파일 있으면 지우고 자기 거 기입

        byte[] input = {65,66,67,68};
        fos.write(input); // 한번에 쓰기

        fos.close(); // 자바 외부 자원 사용 종료 시 항상 close 해야함


        FileInputStream fis = new FileInputStream("temp/hello.dat");
        byte[] readBytes = fis.readAllBytes();
        System.out.println(Arrays.toString(readBytes));
        fis.close();




    }
}
