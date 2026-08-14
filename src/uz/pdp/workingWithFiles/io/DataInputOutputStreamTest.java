package uz.pdp.workingWithFiles.io;

import java.io.*;

public class DataInputOutputStreamTest {
    public static void main(String[] args) throws IOException {
//        output();
//        input();

    }

    private static void input() throws IOException {
        File file = new File("io/readme1.txt");
        FileInputStream fileInputStream = new FileInputStream(file);
        DataInputStream inputStream = new DataInputStream(fileInputStream);
        System.out.println("inputStream.readDouble() = " + inputStream.readDouble());
        System.out.println("inputStream.readLong() = " + inputStream.readLong());
        System.out.println("inputStream.readInt() = " + inputStream.readInt());
    }

    private static void output() throws IOException {
        File file = new File("io/readme1.txt");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        DataOutputStream outputStream = new DataOutputStream(fileOutputStream);

        outputStream.writeDouble(12);
        outputStream.writeLong(12456789);
        outputStream.writeInt(23);
    }
}
