//Q16. Write a Java Program to print a character in single quotes.

import java.util.Scanner;

public class Q16 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a character:");//a
        char c=sc.next().charAt(0);
        System.out.println("\'"+c+"\'");//'a'

    }
}
