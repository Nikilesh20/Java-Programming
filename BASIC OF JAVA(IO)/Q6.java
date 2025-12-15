//Q6. Write a Java Program to print the given fractional number in 2-digit decimal format.

import java.util.Scanner;

public class Q6 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the fractional value:");//35.36473
        double n=sc.nextDouble();
        System.out.printf("2 digit decimal precision:%.2f",n);//35.36
    }
}
