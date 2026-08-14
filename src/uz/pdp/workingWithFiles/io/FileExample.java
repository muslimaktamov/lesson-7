package uz.pdp.workingWithFiles.io;

import java.io.File;

public class FileExample {
    public static void main(String[] args) {
//        File file = new File("io", "readme.txt");
        File file = new File("io", "child/sunchild/subsubchild");

       /* System.out.println("file.isFile() = " + file.isFile());
        System.out.println("file.exists() = " + file.exists());
        System.out.println("file.canExecute() = " + file.canExecute());
        System.out.println("file.canRead() = " + file.canRead());
        System.out.println("file.isDirectory() = " + file.isDirectory());


        System.out.println("file.delete() = " + file.delete());*/

//        System.out.println("file.mkdir() = " + file.mkdir());
        System.out.println("file.mkdir() = " + file.mkdirs());
    }
}
