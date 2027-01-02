package chepter6.io.buffered;

import static chepter6.io.buffered.BufferedConst.*;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadFileV3 {

    public static void main(String[] args) throws IOException {

        FileInputStream fis = new FileInputStream(FILE_NAME);
        long startTime = System.currentTimeMillis();
        BufferedInputStream bis = new BufferedInputStream(fis, BUFFER_SIZE);


        int fileSize = 0;
        int data;

        while ((data = bis.read()) != -1) {
            fileSize ++;
        }
        bis.close();

        long endTime = System.currentTimeMillis();

        System.out.println("File name: " + FILE_NAME);
        System.out.println("File size: " + fileSize / 1024 / 1024 + "MB");
        System.out.println("Time taken: " + (endTime - startTime) + "ms");

    }
}
