package com.company;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class ReadDataFromRohan {
    public static void main(String args[]) throws IOException {
     /*   FileInputStream fis=new FileInputStream("rp.txt");
        FileOutputStream fos=new FileOutputStream("rp.txt");
        String msg="hi";
        byte[] b=msg.getBytes(msg);
        fos.write(b);
        try{
           // fis=new FileInputStream(filename);
           while(fis.read()!=-1){
               System.out.println(fis.read());
           }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

*/

        /*
        String fileName="file3.txt";
        FileOutputStream fos=null;
        FileInputStream fis=null;
        try {
            //Write some data into the file3.txt file
            fos=new FileOutputStream(fileName);//In this case if the file is not there then it will create an file automatically
            String message="Good Evening";
            byte b[]=message.getBytes();
            fos.write(b);
            System.out.println("--Write Data successfully into the file3.txt file--");


            //Read the data from the file3.txt file and display on the console.
            fis = new FileInputStream(fileName);
            fis.read(b);
            //display on the console
            //convert the byte array into the string
            String msg=new String(b);
            System.out.println("--Read the data successfully--");
            System.out.println(msg);

        }catch(FileNotFoundException fne) {
            System.out.println(fne.getMessage());
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {
            try {
                fis.close();
                fos.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }

         */


  /*
        String file="rohan.txt";
        FileInputStream fin=null;
        FileOutputStream fos=null;
        try{
            fos=new FileOutputStream(file);
            String msg="hi";
            byte[] ar=msg.getBytes(msg);
            fos.write(ar);
            fin=new FileInputStream(file);
            byte[] ar1;
            while(fin.read()!=-1){
            int a=fin.read();
            System.out.println((char)a);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

      */
        /*
        String name="rohan.txt";
        FileInputStream fis=null;
        try{
            fis=new FileInputStream(name);
            int a=fis.read();
            do{
                System.out.println((char)a);
            }while((fis.read())!=-1);
        } catch (IOException e) {
            e.printStackTrace();
        }

         */

        /*
        FileOutputStream fos=new FileOutputStream("rohan.txt");
        String msg="Good";
        byte[] ar=msg.getBytes();
        fos.write(ar);
        FileInputStream fis=new FileInputStream("rohan.txt");
        try{
            if(fis.read()!=-1){
                System.out.println((char)fis.read());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

         */

        /*
        FileInputStream fis=null;
        String name="File";
        try{
            fis=new FileInputStream(name);
            int bytedata=fis.read();
            do {
                System.out.println((char)bytedata);
            }while((bytedata=fis.read())!=-1);
        } catch (IOException e) {
            e.printStackTrace();
        }finally {
            fis.close();
        }

         */
        String name="File";
        FileOutputStream fos=new FileOutputStream(name);
        String msg="hi good morning";
        byte[] ar=msg.getBytes();
        fos.write(ar);
        FileInputStream fis1=null;
        System.out.println("data uploaded");
        System.in.read();   // above code will get executed and to c=execute below code we have to press enter
        try{
            fis1=new FileInputStream(name);
            int bytedata=fis1.read();
            do {
                System.out.print((char)bytedata);
            }while((bytedata=fis1.read())!=-1);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
