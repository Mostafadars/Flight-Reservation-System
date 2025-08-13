package com.app.flightreservationsystem.flight;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * This is Flight class the saves the flight data and the methods to get this data
 *
 * @author Mostafa Ali
 * */
public class Flight {
  private int id;
  private String source;
  private String destination;
  private int aircraftId;
  private double price;
  private Date departureDate;
  private Date arrivalDate;
  private int seats;
  private int remSeats;
  private int classId;
  private int adminId;


  /**
   * This is Flight constructor
   * */
  public Flight(String source, String destination, int aircraftId, double price, Date departureDate, Date arrivalDate, int seats, int remSeats ,int classId, int adminId) {
    this.source = source;
    this.destination = destination;
    this.aircraftId = aircraftId;
    this.price = price;
    this.departureDate = departureDate;
    this.arrivalDate = arrivalDate;
    this.seats = seats;
    this.remSeats = remSeats;
    this.classId = classId;
    this.adminId = adminId;
  }

  /**
   * This is getDepartureDate function that get the DepartureDate of the flight
   *
   * @return the DepartureDate of the flight
   * */
  public Date getDepartureDate() {
    return departureDate;
  }

  /**
   * This is getRemSeats function that get the remaining seats of the flight
   *
   * @return the remaining seats of the flight
   * */
  public int getRemSeats() {
    return remSeats;
  }

  /**
   * This is getSeats function that get the num seats of the flight
   *
   * @return the num seats of the flight
   * */
  public int getSeats() {
    return seats;
  }

  /**
   * This is getArrivalDate function that get the ArrivalDate of the flight
   *
   * @return the ArrivalDate of the flight
   * */
  public Date getArrivalDate() {
    return arrivalDate;
  }

  /**
   * This is getClassId function that get the class id of the flight
   *
   * @return the class id of the flight
   * */
  public int getClassId() {
    return classId;
  }

  /**
   * This is getAircraftId function that get the aircraft id of the flight
   *
   * @return the aircraft id of the flight
   * */
  public int getAircraftId() {
    return aircraftId;
  }

  /**
   * This is getDestination function that get the destination of the flight
   *
   * @return the destination of the flight
   * */
  public String getDestination() {
    return destination;
  }

  /**
   * This is getAdminId function that get the admin id of the flight
   *
   * @return the admin id of the flight
   * */
  public int getAdminId() {
    return adminId;
  }

  /**
   * This is getPrice function that get the price of the flight
   *
   * @return the price of the flight
   * */
  public double getPrice() {
    return price;
  }

  /**
   * This is getSource function that get the source of the flight
   *
   * @return the source of the flight
   * */
  public String getSource() {
    return source;
  }

  /**
   * This is getId function that get the id of the flight
   *
   * @return the id of the flight
   * */
  public int getId() {
    return id;
  }

}
