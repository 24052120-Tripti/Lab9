import java.io.*;
import java.util.Scanner;
public class StudentFileDemo {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter the name of existing file: ");
        String fileName = sc.nextLine();
        FileWriter fw = new FileWriter(fileName, true);
        fw.write("Roll No: " + roll + "\n");
        fw.write("Name: " + name + "\n");
        fw.write("Subject: " + subject + "\n");
        fw.write("Marks: " + marks + "\n");
        fw.write("----------------------\n");
        fw.close();
        FileReader fr = new FileReader(fileName);
        BufferedReader br = new BufferedReader(fr);
        System.out.println("\n--- File Content ---");
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();
        sc.close();
    }
}