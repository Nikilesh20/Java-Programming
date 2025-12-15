//Q9. Write a Java Program to print the given hexadecimal number in integer format.

import java.util.Scanner;

public class Q9 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the hexadecimal value:");//F
        String hex=sc.next();
        System.out.println(Integer.parseInt(hex, 16));//15
    }
}
