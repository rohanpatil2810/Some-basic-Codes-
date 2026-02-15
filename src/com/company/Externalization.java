package com.company;

import java.io.*;

public class Externalization {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        String name="Externalization";
        FileOutputStream fos=new FileOutputStream(name);
        ObjectOutputStream oos=new ObjectOutputStream(fos);
        CustomerForExternalization cus=new CustomerForExternalization("1","rohan","rohan123");
      //  oos.writeObject(cus);
        cus.writeExternal(oos);
        FileInputStream fis=new FileInputStream(name);
        ObjectInputStream ois=new ObjectInputStream(fis);
        cus.readExternal(ois);
        System.out.println(cus);
    }
}
