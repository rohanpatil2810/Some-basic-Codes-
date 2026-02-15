package com.company;

interface methodref{
    void method();
}
public class MethodReferance {
    void method(){
        System.out.println("method refarence");
    }
    public static void main(String[] args) {
        MethodReferance mref=new MethodReferance();
        methodref ref=mref::method;
        ref.method();
    }
}
