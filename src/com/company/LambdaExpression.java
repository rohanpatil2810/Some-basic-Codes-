package com.company;

import java.util.function.Predicate;

@FunctionalInterface
interface FunctionalInterface1{
    void m1();
}
interface newfunctionalinterface{
    String m2(String name);
}

public class LambdaExpression {
    public static void main(String[] args) {
        Predicate<Integer> p=(n)-> {
                return (n%2==0?true:false);
                // return false;
        };

        if(p.test(10)){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }

        FunctionalInterface1 fref=()->{
            System.out.println("Lambda Expression");
        };
        fref.m1();
        newfunctionalinterface nfref=(name)->{
            return name;
        };
        System.out.println(nfref.m2("Rohan"));
    }
}
