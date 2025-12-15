//Q21. Write a Java Program to print your roll number and name in the 
// format: Roll No: 123, Name: John

import java.util.Scanner;

public class Q21 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the roll no:");//132
        int rollno=sc.nextInt();
        System.out.println("Enter the name:");//naveen
        sc.nextLine();
        String name=sc.nextLine();
        System.out.println(rollno+"\n"+name);//132
                                            //naveen
    }
}
