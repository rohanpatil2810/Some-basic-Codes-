package com.company;

// /*com.company.inheritanceParentClass
// inheritance - method overloading - method overriding
class inheritanceParentClass{
    public child child;
    inheritanceParentClass(){
        System.out.println("Parentclass");
    }
    void m1(){
        System.out.println("parent method");
    }
    void pm(){
        System.out.println("parent method ---2");
    }
    // overloading -------------------- compile time polymorphism or static polymorphism
    void pm(int n){
        System.out.println(n+" parent method overloading ---3");
    }
}
class child extends inheritanceParentClass{
    child(){
        System.out.println("child class");
    }
    void m2(){
        System.out.println("mehtod child");

    }
    // method overriding -------------------- runtime time polymorphism or dynamic polymorphism
    @Override
    void m1(){
        System.out.println("mehtod child overrding");
   }
}


public class OOPs {
    public static void main(String args[]) {

        // inheritance - method overloading - method overriding
        child cref = new child();
        cref.m2();
        cref.m1();
        System.out.println();
        inheritanceParentClass pref = new inheritanceParentClass();
        pref.m1();
        pref.pm(2);
        System.out.println();
        // Typecasting ---- Upcasting
        System.out.println("Up-casting");
        inheritanceParentClass pc = new child();
        pc.m1();
        pc.pm();

        //  System.out.println("Downcasting");
        //  Typecasting ---- Downcasting
        // child cp=(child)(new inheritanceParentClass());
        //  child cp=(child)pref;
        //   cp.m2();
        //  cp.m1();

    }
}
//   */


/*
abstract class
--------------
        - A class which contain both  method defination and abstract method or
- A class which contain both concreate method and abstract method.
        - If a class contain atlest one abstract method that class should declare with abstract keyword.
        - Once we declare the class as a abstract we can't create an instance/object
        but we can hold an object/instance of it's child class where it has override the abstract method and define the body for that.
        - Apart from abstract and concrete method it also contain the following things:
        -> It contain instance variable.
        -> It contain static variable.
        -> It contain constructor
        -> It contain static method also.


abstract class Calculation{
    Calculation(){}
    public abstract int calc(int  a,int b);
    public void display(int n){
       // int a=add(int a,int b);
       // System.out.println(a);
        System.out.println("you will get the add: "+n);
    }
}
class Addition extends Calculation{
    @Override
    public int calc(int a,int b){
        System.out.println("abstract method ");
        return a+b;
    }
}

public class OOPs {
    public static void main(String args[]){
        // Abstraction
        Calculation abs=new Addition();
        abs.display(abs.calc(2,3));

    }
}

 */

/*
Interface
        ----------

        - Interface is nothing but a specification of method prototype.

        - Interface contain the following things:



        I. Upto JDK 1.7v
        - public static final variables
        - public abstract methods.
        II.Since from JDK 1.8v onwards
        - default methods
        - static methods



interface Bill{
public static final int amount=10;
public abstract int billamount(int unit);
public abstract void display(int amt);
}
class Ebill implements Bill{
    public int billamount(int unit){
        return unit*amount;
    }
    public void display(int amt){
        System.out.println("Bill is:"+amt);
    }
}

public class OOPs {
    public static void main(String args[]) {
        Bill bill=new Ebill();
        bill.billamount(100);
        bill.display(bill.billamount(100));
    }
}
 */
