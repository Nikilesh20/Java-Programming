//Q7. Write a Java Program to print the given integer number in hexadecimal format.

import java.util.Scanner;

public class Q7 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value:");//15
        int n=sc.nextInt();
        System.out.printf("hexadecimal value:%X", n);//F
    }
}
