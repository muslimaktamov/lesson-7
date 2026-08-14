package uz.pdp.workingWithFiles.io.serDser;

import java.io.*;

public class SerializationTest {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        write();
        FileInputStream fileInputStream = new FileInputStream(new File("nio/readme.txt"));
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        Student o = (Student) objectInputStream.readObject();
//        o.setPhoneNumber(null);
        System.out.println(o);
    }

    private static void write() throws IOException {
        Student student = new Student("Batir", "21", "9989932222");
        FileOutputStream outputStream = new FileOutputStream(new File("nio/readme.txt"));
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream);

        objectOutputStream.writeObject(student);
    }
}
