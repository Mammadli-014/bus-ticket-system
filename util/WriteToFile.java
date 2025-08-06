package util;

import java.io.*;
import java.nio.file.*;

public class WriteToFile {

    public static void writeToFile(String fileName, String text) throws Exception {
        try (FileWriter f = new FileWriter(fileName);
             BufferedWriter b = new BufferedWriter(f)) {
            b.write(text);
        }
    }

    public static String readFromFile(String fileName) throws IOException {
        try (FileReader f = new FileReader(fileName);
             BufferedReader b = new BufferedReader(f);
        ) {
            StringBuilder summary = new StringBuilder();
            String bb = b.readLine();
            while (!(bb == null)) {
                summary.append(bb);
                bb = b.readLine();
            }
            return summary.toString();
        }
    }

    public static void writeObjecttoFile(Object o, String fileName) throws IOException {
        try (OutputStream outputStream = new FileOutputStream(fileName,false);
             ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream)) {
            objectOutputStream.writeObject(o);
        }catch (IOException e){
        }
    }

    public static Object readObjectTOFile(String fileName) throws IOException, ClassNotFoundException {
        try (InputStream i = new FileInputStream(fileName);
             ObjectInputStream o = new ObjectInputStream(i)
        ) {
            return o.readObject();
        }
    }

    public static void writeWithBytes(String fileName, String text) throws IOException {
        File f = new File(fileName);
        FileOutputStream fileOutputStream = new FileOutputStream(f);
        byte[] bytes = text.getBytes();
        fileOutputStream.write(bytes);
    }

    public static byte[] readWithBytes(String fileName) throws IOException {
        File f = new File(fileName);
        FileInputStream fileInputStream = new FileInputStream(f);
        byte[] bytesInContent = new byte[(int) f.length()];
        fileInputStream.read(bytesInContent);
        return bytesInContent;
    }

    public static void writeToWithNio(String fileName, String text) throws IOException {
        Path p = Paths.get(fileName);
        Files.write(p, text.getBytes());
    }

    public static byte[] readToWithNio(String fileName) throws IOException {
        Path p = Paths.get(fileName);
        return Files.readAllBytes(p);
    }

    public static void main(String[] args) throws Exception {
        System.out.println(new String(WriteToFile.readToWithNio("Salam.txt")));
    }
}