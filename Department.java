//Department Management

import java.util.Scanner;
public class Department{
    enum dept{
        CSE,ISE,ECE,MECH;
    }  
    public static void main(String[] args){
          Scanner ds= new Scanner(System.in);
          System.out.print("Enter Department: ");
          String input=ds.nextLine().toUpperCase();
          try{
            dept  d = dept.valueOf(input) ;
            System.out.println("Selected Department: " + d); 
          }
          catch(IllegalArgumentException e){
            System.out.println("Invalid Department!");
          }
    }
}

