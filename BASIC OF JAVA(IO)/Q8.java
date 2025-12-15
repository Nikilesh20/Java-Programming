//Q8. Write a Java Program to print the given integer number in octal format.

import java.util.Scanner;

public class Q8 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value:");//25
        int n=sc.nextInt();
        System.out.printf("octal value:%o", n);//31
    }
}
