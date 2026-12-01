import java.util.*;
import java.io.*;

public class SaveStudent {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Age: ");
        double n = sc.nextDouble();
        System.out.print("Name: ");
        String name = sc.next();

//        PrintWriter out = new PrintWriter(new FileWriter("Student.txt"));
//        FileWriter fw = new FileWriter("Students.txt");  // ("Student.txt") => OverWrite.
        FileWriter fw = new FileWriter("Students.txt", true);  // ("Student.txt", true) => Append.
        PrintWriter pw = new PrintWriter(fw);
        pw.printf("Name: %s%n", name);
        pw.printf("Age: %.2f%n", n);
        pw.close();

        System.out.println("Saved to Student.txt");

    }
}
