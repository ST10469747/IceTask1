/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask1;

/**
 *
 * @author lab_services_student
 */
public class IceTask1 {

    public static void main(String[] args) {
        String name = "Bonolo";
        int studentnumber = 24;
        double coursefee = 4800.00;
        boolean registerd = true;
        final double REGISTRATION_FEE = 200.00; //declare constant
        double totalAmount = coursefee +  REGISTRATION_FEE; // calculate totalAmount
        
        System.out.println("my name is: " + name);
        System.out.println("My student number is: " + studentnumber);
        System.out.println("My fee is: " + coursefee);
        System.out.println("My registration is:" + registerd);
        System.out.println("My registration fee is:" +  REGISTRATION_FEE);
        System.out.println("My totalAmount is:" + totalAmount);
    }
}
