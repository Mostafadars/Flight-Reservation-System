package com.app.flightreservationsystem.users;

import com.app.flightreservationsystem.db.DbExe;

import java.sql.ResultSet;
import java.util.regex.Pattern;

public class User {
  public boolean is_logged_in = false;
  protected int ID;
  protected String Name;
  protected String Email;
  protected String Phone;
  protected String Address;
  protected String Password;
//    protected ResultSet rs = null;

  public int getID() {
    return ID;
  }

  public String getAddress() {
    return Address;
  }

  public String getEmail() {
    return Email;
  }

  public String getName() {
    return Name;
  }

  public String getPassword() {
    return Password;
  }

  public String getPhone() {
    return Phone;
  }

  public void setAddress(String address) {
    Address = address;
  }

  public void setEmail(String email) {
    Email = email;
  }

  public void setID(int ID) {
    this.ID = ID;
  }

  public void setName(String name) {
    Name = name;
  }

  public void setPassword(String password) {
    Password = password;
  }

  public void setPhone(String phone) {
    Phone = phone;
  }

  protected boolean validateEmail(String email) {
    String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    Pattern pattern = Pattern.compile(emailRegex);
    return pattern.matcher(email).matches();
  }

  protected boolean validatePhoneNumber(String phone) {
    String phoneRegex = "^01[0125]\\d{8}$";
    Pattern pattern = Pattern.compile(phoneRegex);
    return pattern.matcher(phone).matches();
  }
}
