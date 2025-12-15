//Q15. Write a Java Program to print two numbers in two lines.

import java.util.Scanner;

public class Q15 {
    public static void main(String[]args)
    {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter a value:");//1
       int a=sc.nextInt();
       System.out.println("Enter b value:");//2
       int b=sc.nextInt();
       System.out.println(a+"\n"+b);//1
                                    //2
    }
}
