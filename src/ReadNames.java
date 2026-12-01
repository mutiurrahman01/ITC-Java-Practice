import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class ReadNames {

    static void main(String[] args)throws Exception {
//
//        BufferedReader br = new BufferedReader(new FileReader("Students.txt"));
//        String line = br.readLine();
//        while (line != null) {
//            System.out.println(line);
//            line = br.readLine(); // next line read karein
//        }
//        br.close();
        FileReader fr = new FileReader("names.txt");
        BufferedReader br = new BufferedReader(fr);

        String line = br.readLine();
        int count = 0;
        while (line != null){
            count++;
            System.out.println(count +". "+ line);
            line = br.readLine();
        }
        System.out.println("Total lines is "+count);
        br.close();
    }
}
