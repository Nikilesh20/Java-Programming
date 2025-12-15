//Q10. Write a Java Program to print the given octal number in integer format.

import java.util.Scanner;

public class Q10 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the octal value:");//31
        String oct=sc.next();
        System.out.println(Integer.parseInt(oct, 8));//25
    }
}
