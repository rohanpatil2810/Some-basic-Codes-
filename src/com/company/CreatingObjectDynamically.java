package com.company;
import java.lang.*;
import java.util.Scanner;

import static java.lang.Class.forName;
// import static javax.xml.xpath.XPathFactory.newInstance;

public class CreatingObjectDynamically {
    public static void main(String args[]) throws ClassNotFoundException, InstantiationException, IllegalAccessException {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter class name");
        String name=sc.nextLine();  // to load the class, class should contain the default constructor
        Class cref=Class.forName(name); // forName method is use to load the provided class:- so we are checking by giving absolute class name com.company.inheritanceParentClass, as we are cchecking inheritanceParentClass, we can also check for its child classes
        Object o= cref.newInstance();   // newInstance method is use to get the object of the parent class
        if(o instanceof inheritanceParentClass){
            System.out.println("yes");
        }
        else{
            System.out.println("No");
        }
    }
}
