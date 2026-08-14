package uz.pdp.workingWithFiles.io.serDser;

import java.io.*;

public class ExternalizationTest {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
//        write();
        FileInputStream fileInputStream = new FileInputStream(new File("nio/readme3.txt"));
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        Student1 o = (Student1) objectInputStream.readObject();
        System.out.println(o);
    }

    private static void write() throws IOException {
        Student1 student = new Student1("Batir", "21", "9989932222");
        FileOutputStream outputStream = new FileOutputStream(new File("nio/readme3.txt"));
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream);

        objectOutputStream.writeObject(student);
    }
}
