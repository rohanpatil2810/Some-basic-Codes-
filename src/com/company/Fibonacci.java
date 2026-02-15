package com.company;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String ars[]){
        int a=0,b=1,c=a+b;
        Scanner sc=new Scanner(System.in);
        System.out.println("Tujhe kaha tak chahiye fibonacci series bata");
        int d=sc.nextInt();
        System.out.print(a+" ");
        System.out.print(b+" ");
        while(d>=c){
            System.out.print(c+" ");
            a=b;
            b=c;
            c=a+b;
        }
        int n=123421;
        int temp=n;
        int sum=0;
        System.out.println();
        while(n!=0){
            sum=sum*10+n%10;
            n=n/10;
        }
        System.out.println(sum);
        if(temp==sum){
            System.out.println("yes");
        }
        else         System.out.println("no");
    }
}
