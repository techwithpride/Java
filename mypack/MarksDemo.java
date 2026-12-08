//Marks calculation 

package mypack;
import java.util.Scanner;
public class MarksDemo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks of Subject1: ");
        String s1 = sc.nextLine();
        System.out.print("Enter marks of Subject2: ");
        String s2 = sc.nextLine();
        System.out.print("Enter marks of subject3: ");
        String s3 = sc.nextLine();
        Integer mark1 = Integer.valueOf(s1);
        Integer mark2 = Integer.valueOf(s2);
        Integer mark3 = Integer.valueOf(s3);
        int total = mark1+mark2+mark3;
        double average = total/3.0;
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        sc.close();
    }
    
}
