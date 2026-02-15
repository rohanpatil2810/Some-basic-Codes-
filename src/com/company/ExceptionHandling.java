package com.company;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class ExceptionHandling {
    public static void main(String args[]) throws IOException {
      /* FileInputStream fis=null;
       String name="File2";
       try {
           fis=new FileInputStream(name);
           byte[] ar=fis.readAllBytes();
           for(int i=0;i<ar.length;i++){
               System.out.print((char)ar[i]);
           }
       } catch (FileNotFoundException e) {
           e.printStackTrace();
       } catch (IOException e) {
           e.printStackTrace();
       }
       finally {
           fis.close();
       }

       */
        @SuppressWarnings({ "unchecked", "rawtypes" })
     //           op =1;
        ArrayList ar=new ArrayList();
        ar.add(1);
        ar.add('a');
        System.out.println(ar);
    }
}
