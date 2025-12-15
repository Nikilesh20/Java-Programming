//Q18. Write a Java Program to print your date of birth in the format DD/MM/YYYY.

import java.util.Scanner;

public class Q18 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int day=sc.nextInt();//20
        int month=sc.nextInt();//01
        int year=sc.nextInt();//2006
        System.out.printf("DOB:%02d/%02d/%4d",day,month,year);//DOB:20/01/2006
    }
}
