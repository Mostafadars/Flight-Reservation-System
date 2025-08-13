package com.app.flightreservationsystem.aircraft;

public class Aircraft {
  private int id;
  private int seats;
  private String type;
  private String model;



  public Aircraft(int id ,int seats ,String type, String model) {
    this.id = id;
    this.seats = seats;
    this.type = type;
  }


  public int getId() {return id; }

  public int getSeats() { return seats; }

  public String getType() {
    return type;
  }

  public String model() {
    return model;
  }

}
