/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.student_management;

   import java.util.ArrayList;
   import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
   import java.util.*;
import java.util.IllegalFormatCodePointException;

public class Student_Management {

 
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Data_Student> save_data = new ArrayList<>(); 
        System.out.println("Welcome my programm \nenter your data.... ");
        Data_Student s_0 = new Data_Student();
        save_data.add(s_0);
        

        System.out.println("if ypu want more add stident enter 1 if no enter 2");
        System.out.println("1-yes\n2-No");
        int choise = scan.nextInt();
        int i =1;
        if(choise == 1)
        {
            while(true)
            {
              Data_Student s_i = new Data_Student();
              save_data.add(s_i);
              i+=1;
              System.out.println("if ypu want more add stident enter 1 if no enter 2");
        System.out.println("1-yes\n2-No");
              int choise2 = scan.nextInt();
                if(choise2 == 1)
                {
                    continue;
                }
                else break;
            }
        }
        else System.out.println("Done");
        
      try(PrintWriter write = new PrintWriter(new FileWriter("SaveData.txt")))
      {
          for(int j=0; j<save_data.size(); j++)
          {
              write.println(save_data.get(j).print_Info());
             
          }
              
      }
      catch(IOException e)
      {
          System.out.println(e.getMessage());
      }
        
//       for(int j=0; j<save_data.size(); j++)
//          {
//              System.out.println(save_data.get(j).print_Info());
//             
//          }
        
    }
}
