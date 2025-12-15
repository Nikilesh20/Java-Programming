//Q25. Write a Java Program to print your address in multiple lines using \n.

import java.util.Scanner;

public class Q25 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        String name=sc.next();
        int doorno=sc.nextInt();
        String street=sc.next();
        String taluk=sc.next();
        String dis=sc.next();
        int pincode=sc.nextInt();
        System.out.println(name+"\n"+doorno+"\n"+street+"\n"+taluk+"\n"+dis+"\n"+pincode);
    }
}
