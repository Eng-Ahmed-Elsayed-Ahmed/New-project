/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.student_management;
import java.util.Scanner;
public class Data_Student {
    
    
    Scanner scan = new Scanner(System.in);
    private String name;
    private int age;
    private float Marke;
    private int Academic_Stage;
    
    public Data_Student()
    {
        System.out.println("Enter your name: ");
        this.name = scan.nextLine();
        System.out.println("Enter your age : ");
        this.age = scan.nextInt();
        scan.nextLine();
        System.out.println("Enter your marke: ");
        this.Marke= scan.nextFloat();
        System.out.println("Enter your Academic_Stage: ");
        this.Academic_Stage = scan.nextInt();
    }
    
    public String print_Info()
    {
        return "Name: " + name + "| Age: " + age + "| Marke: "+ Marke+ "| Academic_Stage: " + Academic_Stage;
    }
    
    
}
