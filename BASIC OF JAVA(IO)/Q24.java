//Q24. Write a Java Program to print current time in the format HH:MM:SS.

import java.util.Scanner;

public class Q24 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int hour=sc.nextInt();//12
        int min=sc.nextInt();//00
        int sec=sc.nextInt();//00
        System.out.printf("HH:MM:SS-> %02d:%02d:%02d",hour,min,sec);//HH:MM:SS->12:00:00
    }
}
