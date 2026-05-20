package day2;

import java.util.Scanner;

public class Natural{
    public static void main(String[] args){
        int i;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n = sc.nextInt();

        System.out.println("First"  + n +  "Natural numbers are: ");
        for(i=1 ;i<=n ;i++) {
            System.out.println(i);
        }

    }
}