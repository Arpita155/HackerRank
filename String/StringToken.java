import java.io.*;
import java.util.*;

public class StringToken {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
        // Write your code here.
        s = s.replaceAll("[^A-Za-z]"," ");
        String[] tokens = s.trim().split("\\s+");
        System.out.println(tokens.length);
        for(String t : tokens){
            System.out.println(t);
        }
        
        scan.close();
    }
}
