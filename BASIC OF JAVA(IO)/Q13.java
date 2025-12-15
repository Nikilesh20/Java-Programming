//Q13. Write a Java Program to print two numbers with a space between them.

import java.util.Scanner;

public class Q13 {
    public static void main(String[]args)
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter a value:");//1
       int a=sc.nextInt();
       System.out.println("Enter b value:");//2
       int b=sc.nextInt();
       System.out.println(a+" "+b);//1 2
    }
}
