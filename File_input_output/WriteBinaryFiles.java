package File_input_output;

import java.io.FileOutputStream;
import java.io.IOException;

public class WriteBinaryFiles {


    public static void main(String[] args) {
        try (FileOutputStream fos = new FileOutputStream
        ("C:\\Users\\Blossom\\Downloads\\binary.dat")) {
            byte[] data = {0x48, 0x64, 0x6C, 0x6F}; //"Hello" in bytes
            // new String().getbyte();
            fos.write(data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
