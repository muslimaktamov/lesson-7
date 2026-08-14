package uz.pdp.workingWithFiles.io;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReadeWriterExample {
    public static void main(String[] args) throws IOException {
//        read();
        write();
    }

    private static void write() throws IOException {
        try (FileWriter fileWriter = new FileWriter(new File("io", "readme3.txt"), true)) {
            fileWriter.write("Salom Batir\n");
            fileWriter.write("Salom Abdug'ani\n");
        }
    }

    private static void read() throws IOException {
        FileReader fileReader = new FileReader(new File("io", "readme.txt"));
        StringBuilder builder = new StringBuilder();
        int i;
        while ((i = fileReader.read()) != -1) {
            builder.append((char) i);
        }
        System.out.println("builder = " + builder);
        fileReader.close();
    }
}
