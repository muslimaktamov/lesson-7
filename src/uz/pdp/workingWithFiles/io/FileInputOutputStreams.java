package uz.pdp.workingWithFiles.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileInputOutputStreams {
    public static void main(String[] args) throws IOException {
//        write();
        File file = new File("io/readme.txt");
       try (FileInputStream fileInputStream = new FileInputStream(file)){
            byte[] bytes = fileInputStream.readAllBytes();
            String text = new String(bytes);
            System.out.println("text = " + text);
        }
    }

    private static void write() throws IOException {
        File file = new File("io/readme.txt");
        FileOutputStream outputStream = new FileOutputStream(file);
        outputStream.write("Hello G64".getBytes());
        outputStream.close();
    }
}
