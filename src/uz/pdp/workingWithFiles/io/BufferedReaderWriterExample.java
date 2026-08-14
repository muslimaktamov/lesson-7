package uz.pdp.workingWithFiles.io;

import java.io.*;

public class BufferedReaderWriterExample {
    public static void main(String[] args) throws IOException {
//        read();
        File file = new File("io/readme5.txt");
        FileWriter out = new FileWriter(file);
        BufferedWriter bufferedWriter = new BufferedWriter(out);
        bufferedWriter.write("Uzur");
        bufferedWriter.flush();
        bufferedWriter.close();
    }

    private static void read() throws IOException {
        File file = new File("io/readme3.txt");
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        StringBuilder builder = new StringBuilder();

        while (bufferedReader.ready()) {
            builder.append(bufferedReader.readLine()).append("\n");
        }
        System.out.println(builder);
        bufferedReader.close();
    }
}
