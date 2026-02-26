import java.io.*;
import java.util.Scanner;
public class FileCount {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file name: ");
        String fileName = sc.nextLine();
        FileReader fr = new FileReader(fileName);
        BufferedReader br = new BufferedReader(fr);
        int characters = 0;
        int words = 0;
        int lines = 0;
        String line;
        while ((line = br.readLine()) != null) {
            lines++;
            characters += line.length();
            String[] wordArray = line.split("\\s+");

            if (!line.trim().isEmpty()) {
                words += wordArray.length;
            }
        }
        br.close();
        sc.close();
        System.out.println("No. of characters - " + characters);
        System.out.println("No. of lines - " + lines);
        System.out.println("No. of words - " + words);
    }
}