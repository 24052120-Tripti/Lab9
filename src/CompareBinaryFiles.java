import java.io.FileInputStream;
import java.io.IOException;
public class CompareBinaryFiles {
    public static void main(String[] args) throws IOException {
        FileInputStream file1 = new FileInputStream("file1.bin");
        FileInputStream file2 = new FileInputStream("file2.bin");
        int byte1, byte2;
        int position = 1;
        boolean equal = true;
        while (true) {
            byte1 = file1.read();
            byte2 = file2.read();
            if (byte1 == -1 && byte2 == -1)
                break;
            if (byte1 != byte2) {
                equal = false;
                System.out.println(
                        "Two files are not equal: byte position at which two files differ is " + position
                );
                break;
            }
            position++;
        }
        if (equal) {
            System.out.println("Two files are equal");
        }
        file1.close();
        file2.close();
    }
}