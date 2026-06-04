package File_input_output;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {
    

    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Blossom\\Downloads\\blossom.txt"))) {
            String Line;
            while ((Line = br.readLine()) != null) {
                System.out.println(Line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            System.out.println("File reading completed");
        }
    }
}

