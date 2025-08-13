package com.app.flightreservationsystem.users;
import com.app.flightreservationsystem.db.DbExe;
import com.app.flightreservationsystem.gui.GuiApi;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.*;

import java.util.Objects;
import java.util.Scanner;
import java.util.Vector;
import java.util.regex.Pattern;

public class Admin extends User {
  private GuiApi guiApi = new GuiApi();
  private DbExe db = new DbExe();
  ResultSet rs = null;
  public Admin() {}
  public void Register() {
    rs = db.getRs("select * from Admin");
    Admin admin = new Admin();
    Stage stage = guiApi.InsertStage("Register");
    Scene scene = guiApi.InsertScene(stage);
    TextField userName = guiApi.InsertTextField(scene, "Enter username: ");
    TextField email = guiApi.InsertTextField(scene, "Enter email: ");
    PasswordField password = guiApi.InsertPasswordField(scene, "Enter password: ");
    TextField phone = guiApi.InsertTextField(scene, "Enter phone number: ");
    TextField Address = guiApi.InsertTextField(scene, "Enter address: ");
    Button submit = guiApi.InsertButton(scene, "Submit");
    stage.show();
    submit.setOnAction(e -> {
      String userNameInput = guiApi.GetInputFromField(userName);
      String emailInput = guiApi.GetInputFromField(email);
      String passwordInput = guiApi.GetInputFromField(password);
      String phoneInput = guiApi.GetInputFromField(phone);
      String addressInput = guiApi.GetInputFromField(Address);
      if (userNameInput.isEmpty() || emailInput.isEmpty() ||
          passwordInput.isEmpty() || phoneInput.isEmpty() ||
          addressInput.isEmpty()) {
        guiApi.showErrorPopup("Error", "Please fill all fields");
      } else if (!validateEmail(emailInput)) {
        guiApi.showErrorPopup("Error", "invalid email");
      } else if (!validatePhoneNumber(phoneInput)) {
        guiApi.showErrorPopup("Error", "invalid phone number");
      } else {
        admin.setName(userNameInput);
        admin.setEmail(emailInput);
        admin.setPassword(passwordInput);
        admin.setPhone(phoneInput);
        admin.setAddress(addressInput);
        try {
          rs.moveToInsertRow();
          rs.updateString("name", userNameInput);
          rs.updateString("email", emailInput);
          rs.updateString("password", passwordInput);
          rs.updateString("phone", phoneInput);
          rs.updateString("address", addressInput);
          rs.insertRow();
          admin.is_logged_in = true;
        } catch (SQLException ex) {
          System.out.println(ex.getMessage());
        }
        stage.hide();
      }
    });
  }
  public void delete_(){
    Scanner scanner = new Scanner(System.in);
    int choice;
    do{
      System.out.println("1.Delete Admin\n2.Delete Customer");
      choice = scanner.nextInt();
    }while(choice!= 1 && choice != 2);
    if(choice == 1) {
      scanner.nextLine();
      System.out.println("Enter Admin name you want to delete:");
      String Uname = scanner.nextLine();
      System.out.println("Enter his/her password:");
      String pass = scanner.nextLine();
      rs = db.getRs("select * from Admin");
      try {

        while (rs.next()) {
          if (Objects.equals(rs.getString("name"), Uname) && Objects.equals(rs.getString("password"), pass)) {
            rs.deleteRow();
            break;
          }
        }

      } catch (SQLException e) {
        System.out.println(e.getMessage());
      }
    }
    else{
      scanner.nextLine();
      System.out.println("Enter customer name you want to delete:");
      String Uname = scanner.nextLine();
      System.out.println("Enter his/her password:");
      String pass = scanner.nextLine();
      rs = db.getRs("select * from Customer");
      try {
        while (rs.next()) {
          if (Objects.equals(rs.getString("name"), Uname) && Objects.equals(rs.getString("password"), pass)) {
            rs.deleteRow();
            break;
          }
        }

      } catch (SQLException e) {
        System.out.println(e.getMessage());
      }
    }
  }

  public void updateProfile(int adminId) {
    Stage stage = guiApi.InsertStage("Update");
    Scene scene = guiApi.InsertScene(stage);
    TextField userName = guiApi.InsertTextField(scene, "Enter username: ");
    TextField email = guiApi.InsertTextField(scene, "Enter email: ");
    PasswordField password = guiApi.InsertPasswordField(scene, "Enter password: ");
    TextField phone = guiApi.InsertTextField(scene, "Enter phone number: ");
    TextField Address = guiApi.InsertTextField(scene, "Enter address: ");
    Button submit = guiApi.InsertButton(scene, "Update");
    userName.setText(this.getName());
    email.setText(this.getEmail());
    password.setText(this.getPassword());
    phone.setText(this.getPhone());
    Address.setText(this.getAddress());
    stage.show();
    submit.setOnAction(e -> {
      String userNameInput = guiApi.GetInputFromField(userName);
      String emailInput = guiApi.GetInputFromField(email);
      String passwordInput = guiApi.GetInputFromField(password);
      String phoneInput = guiApi.GetInputFromField(phone);
      String addressInput = guiApi.GetInputFromField(Address);
      Vector<Vector<String>> sameEmail = db.dmlExe("Select email From Admin where email = '" + emailInput + "';");
      Vector<Vector<String>> samePhone = db.dmlExe("Select phone From Admin where phone = '" + phoneInput + "';");
      rs = db.getRs("select * from Admin where id = " + adminId +";");
      try {
        rs.next();
      } catch (SQLException ex) {
        System.out.println(ex.getMessage());
      }
      if (userNameInput.isEmpty() || emailInput.isEmpty() ||
          passwordInput.isEmpty() || phoneInput.isEmpty() ||
          addressInput.isEmpty()) {
        guiApi.showErrorPopup("Error", "Please fill all fields");
      } else if (!validateEmail(emailInput)) {
        guiApi.showErrorPopup("Error", "invalid email");
      } else if (sameEmail.size() != 0 && !Objects.equals(sameEmail.get(0).get(0), this.getEmail())) {
        guiApi.showErrorPopup("Error", "Email already exists");
      } else if (!validatePhoneNumber(phoneInput)) {
        guiApi.showErrorPopup("Error", "invalid phone number");
      } else if (samePhone.size() != 0 && !Objects.equals(samePhone.get(0).get(0), this.getPhone())) {
        guiApi.showErrorPopup("Error", "Phone number already exists");
      } else {
        try {
          this.setName(userNameInput);
          this.setEmail(emailInput);
          this.setPassword(passwordInput);
          this.setPhone(phoneInput);
          this.setAddress(addressInput);
          rs.updateString("name", userNameInput);
          rs.updateString("email", emailInput);
          rs.updateString("password", passwordInput);
          rs.updateString("phone", phoneInput);
          rs.updateString("address", addressInput);
          rs.updateRow();
        } catch (SQLException ex) {
          System.out.println(ex.getMessage());
        }
        stage.hide();
      }
    });
  }

  public Admin login(Button loginButton) {
    Stage stage = guiApi.InsertStage("Login");
    Scene scene = guiApi.InsertScene(stage);
    TextField email = guiApi.InsertTextField(scene, "Enter email: ");
    PasswordField password = guiApi.InsertPasswordField(scene, "Enter password: ");
    Button submit = guiApi.InsertButton(scene, "Submit");
    stage.show();
    submit.setOnAction(e -> {
      String emailInput = guiApi.GetInputFromField(email);
      String passwordInput = guiApi.GetInputFromField(password);
      rs = db.getRs("select * from Admin where email = '" + emailInput + "' AND password = '" + passwordInput + "';");
      try {
        if (!rs.next()) {
          guiApi.showErrorPopup("Error", "Wrong email or password");
        } else {
          this.setName(rs.getString("name"));
          this.setEmail(emailInput);
          this.setPhone(rs.getString("phone"));
          this.setAddress(rs.getString("address"));
          this.setID(rs.getInt("id"));
          this.setPassword(rs.getString("password"));
          this.is_logged_in = true;
          guiApi.showErrorPopup("Success", "Logged in successfully");
          stage.hide();
          loginButton.fire();
        }
      } catch (SQLException ex) {
        System.out.println(ex.getMessage());
      }
    });
    return this;
  }

  public void logout() {
    this.is_logged_in = false;
    this.setName("");
    this.setEmail("");
    this.setPhone("");
    this.setAddress("");
    this.setID(0);
    this.setPassword("");
  }

  public void delete(int adminId) {
    db.ddlExe("delete from Admin where id = " + adminId + ";");
    logout();
  }

  public void printall(){
    Scanner scanner = new Scanner(System.in);
    int choice;
    do{
      System.out.println("1.Print all Admins\n2.Print all Customers");
      choice = scanner.nextInt();
    }while(choice!= 1 && choice != 2);
    if(choice == 1) {
      Vector<Vector<String>> vec = db.dmlExe("select * from Admin;");
      for (int i = 0; i < vec.size(); i++) {
        System.out.println(vec.get(i));
      }
    }
    else{
      Vector<Vector<String>> vec = db.dmlExe("select * from Customer");
      for (int i = 0; i < vec.size(); i++) {
        System.out.println(vec.get(i));
      }
    }
  }

  public void modify_data(){
    if(!this.is_logged_in)
      return;
    Scanner scanner = new Scanner(System.in);
    int choice;
    char cha;
    do{
      System.out.print("1.change password\n2.change user name\n3.change phone number\n4.change address\n5.change email");
      choice = scanner.nextInt();
      if(choice == 1){
        scanner.nextLine();
        System.out.print("Enter old password:");
        String oldpass = scanner.nextLine();

        scanner.nextLine();
        System.out.println("Enter New password:");
        String Npass = scanner.nextLine();
        rs = db.getRs("select * from Admin where id = '"+this.getID()+"';");
        try {
          while(rs.next()){
            if(Objects.equals(rs.getString("name"), getName()) && rs.getInt("id") == this.ID){
              this.setPassword(Npass);
              rs.updateString("password",Npass);
              rs.updateRow();
            }
            else if(rs.getInt("id") == this.ID && !Objects.equals(rs.getString("password"), oldpass)){
              System.out.println("incorrect old password!");
            }
          }
        }
        catch (SQLException e){
          System.out.println(e.getMessage());
        }
      }
      else if(choice == 2){
        scanner.nextLine();
        System.out.println("Enter  new user name:");
        String Nname = scanner.nextLine();
        rs = db.getRs("select * from Admin where id = '"+this.getID()+"';");
        try {
          while(rs.next()){
            if(Objects.equals(rs.getString("name"), getName()) && rs.getInt("id") == this.ID){
              this.setName(Nname);
              rs.updateString("name",Nname);
              rs.updateRow();
            }
          }
        }
        catch (SQLException e){
          System.out.println(e.getMessage());
        }
      }
      else if(choice == 3){
        scanner.nextLine();
        System.out.println("Enter new phone number:");
        String Nphone = scanner.nextLine();
        rs = db.getRs("select * from Admin where id = '"+this.getID()+"';");
        try {
          while(rs.next()){
            if(Objects.equals(rs.getString("name"), getName()) && rs.getInt("id") == this.ID){
              this.setPhone(Nphone);
              rs.updateString("phone",Nphone);
              rs.updateRow();
            }
          }
        }
        catch (SQLException e){
          System.out.println(e.getMessage());
        }
      }
      else if(choice == 4){
        scanner.nextLine();
        System.out.println("Enter new address:");
        String Naddress = scanner.nextLine();
        rs = db.getRs("select * from Admin where id = '"+this.getID()+"';");
        try {
          while(rs.next()){
            if(Objects.equals(rs.getString("name"), getName()) && rs.getInt("id") == this.ID){
              this.setAddress(Naddress);
              rs.updateString("address",Naddress);
              rs.updateRow();
            }
          }
        }
        catch (SQLException e){
          System.out.println(e.getMessage());
        }
      }
      else if(choice == 5){
        scanner.nextLine();
        System.out.println("Enter new email:");
        String Nemail = scanner.nextLine();
        rs = db.getRs("select * from Admin where id = '"+this.getID()+"';");
        try {
          while(rs.next()){
            if(Objects.equals(rs.getString("name"), getName()) && rs.getInt("id") == this.ID){
              this.setEmail(Nemail);
              rs.updateString("email",Nemail);
              rs.updateRow();
            }
          }
        }
        catch (SQLException e){
          System.out.println(e.getMessage());
        }
      }
      System.out.println("Do you want to change another data? (Y/N):");
      cha = scanner.next().charAt(0);
    } while(cha == 'Y' || cha == 'y');
  }

  public void Admin_menu(){
    Scanner scanner = new Scanner(System.in);
    int choice;
    while(true) {
      do {
        System.out.println("1.Change my details\n2.Delete(admin or customer)\n3.Print all(Admins or customers)\n4.logout");
        choice = scanner.nextInt();
      } while (choice < 1 || choice > 4);
      if (choice == 1)
        this.modify_data();
      else if (choice == 2)
        delete_();
      else if (choice == 3)
        printall();
      else{
        this.is_logged_in = false;
        break;
      }
    }
  }

}
