//Q22. Write a Java Program to print your marks in 5 subjects each on a new line.

import java.util.Scanner;

public class Q22 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your 5 subject marks:");
        int mark1=sc.nextInt();//56
        int mark2=sc.nextInt();//87
        int mark3=sc.nextInt();//56
        int mark4=sc.nextInt();//84
        int mark5=sc.nextInt();//86
        System.out.println("Your 5 subject marks:\n"+mark1+"\n"+mark2+"\n"+mark3+"\n"+mark4+"\n"+mark5);
        //Your 5 subject marks:
        //56
        //87
        //56
        //84
        //86
    }
}
