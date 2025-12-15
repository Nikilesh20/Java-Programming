//Q12. Write a Java Program to print the character for the given ASCII value.

import java.util.Scanner;

public class Q12 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the ascii value:");//65
        int ascii=sc.nextInt();
        System.out.println((char)ascii);//A
    }
}
