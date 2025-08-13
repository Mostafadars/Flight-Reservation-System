//package com.app.flightreservationsystem.users;
//
//import com.app.flightreservationsystem.db.DbExe;
//
//import java.sql.*;
//
//import java.util.Scanner;
//public class manage_user {
//  public void menu(){
//    Scanner scanner = new Scanner(System.in);
//    int choice, choice2;
//    while(true) {
//      do {
//        System.out.println("1.login\n2.register\n3.Exit");
//        choice = scanner.nextInt();
//      } while (choice > 3 || choice < 1);
//      if (choice == 3)
//        return;
//      else if (choice == 1) {
//        do {
//          System.out.println("1.Login Admin\n2.Login Customer");
//          choice2 = scanner.nextInt();
//        } while (choice2 != 1 && choice2 != 2);
//        if (choice2 == 1) {
//          Admin admin = new Admin();
//          admin = admin.login();
//          if (admin.is_logged_in){
//            System.out.println("Login successful!");
//            admin.Admin_menu();
//          }
//          else
//            System.out.println("Failed login!");
//        } else {
//          Customer customer = new Customer();
//          customer = customer.login();
//          if (customer.is_logged_in){
//            System.out.println("Login successful!");
//            customer.customer_menu();
//
//          }
//          else
//            System.out.println("Failed login!");
//        }
//      } else{
//        do {
//          System.out.println("1.Register Admin\n2.Register Customer");
//          choice2 = scanner.nextInt();
//        } while (choice2 != 1 && choice2 != 2);
//        if (choice2 == 1) {
//          Admin admin = new Admin();
//          admin = admin.Register();
//          if(admin.is_logged_in){
//            System.out.println("Registration successful!");
//            admin.Admin_menu();
//          }
//          else
//            System.out.println("registration failed!");
//        } else {
//          Customer customer = new Customer();
//          customer = customer.Register();
//          if(customer.is_logged_in){
//            System.out.println("Registration successful!");
//            customer.customer_menu();
//          }
//          else
//            System.out.println("registration failed!");
//        }
//      }
//    }
//  }
//}
