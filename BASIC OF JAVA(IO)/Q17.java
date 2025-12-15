//Q17. Write a Java Program to print two words in double quotes.

import java.util.Scanner;

public class Q17 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string:");//a
        String name=sc.nextLine();
        System.out.println("\""+name+"\"");//"a"

    }
}
