package File_input_output;

import java.io.BufferedWriter;
import java.io.*;

public class WriteFile {
    

    public static void main(String[] args) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter
        ("C:\\\\Users\\\\Blossom\\\\Downloads\\\\blossom.txt"))) {
            bw.write("Hello, World!");
            bw.newLine();
            bw.write("This is a test file.");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            System.out.println("File writing completed");
        }
    }
}
