package com.app.flightreservationsystem;

import com.app.flightreservationsystem.aircraft.AircraftManager;
import com.app.flightreservationsystem.booking.BookingManager;
import com.app.flightreservationsystem.flight.FlightClassMgr;
import com.app.flightreservationsystem.flight.FlightClassMgr;
import com.app.flightreservationsystem.flight.FlightManager;
import com.app.flightreservationsystem.gui.GuiApi;
import com.app.flightreservationsystem.users.Admin;
import com.app.flightreservationsystem.users.Customer;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Vector;

public class Main extends Application {
  private GuiApi gui = new GuiApi();
  private Customer customerMgr = new Customer();
  private Admin adminMgr = new Admin();
  private FlightManager flightMgr = new FlightManager();
  private FlightClassMgr flightClassMgr = new FlightClassMgr();
  private AircraftManager aircraftMgr = new AircraftManager();
  private BookingManager bookingMgr = new BookingManager();

  private void RunAircraftMenu() {
    Stage stage = gui.InsertStage("Aircraft Menu");
    Scene scene = gui.InsertScene(stage);
    Button addBtn = gui.InsertButton(scene, "Add Aircraft");
    Button deleteBtn = gui.InsertButton(scene, "Delete Aircraft");
    Button printAllBtn = gui.InsertButton(scene, "Print All Aircrafts");
    Button backBtn = gui.InsertButton(scene, "Back");
    stage.show();
    addBtn.setOnAction(e->{
      aircraftMgr.addAircraft();
    });
    deleteBtn.setOnAction(e->{
      aircraftMgr.removeAircraft();
    });
    printAllBtn.setOnAction(e->{
      aircraftMgr.printAllAircrafts();
    });
    backBtn.setOnAction(e->{
      stage.hide();
      RunAdminMenu();
    });
  }

  private void RunBookingMenu(int customerId) {
    Stage stage = gui.InsertStage("Book Menu");
    Scene scene = gui.InsertScene(stage);
    Button bookBtn = gui.InsertButton(scene, "Book Flight");
    Button deleteBookBtn = gui.InsertButton(scene, "Delete Booking");
    Button printAllBookingsBtn = gui.InsertButton(scene, "Print All Bookings");
    Button printAllFlightsBtn = gui.InsertButton(scene, "Print All Flights");
    Button backBtn = gui.InsertButton(scene, "Back");
    stage.show();
    bookBtn.setOnAction(e->{
      try {
        bookingMgr.Book(customerId);
      } catch (Exception exception) {
        exception.printStackTrace();
      }
    });
    deleteBookBtn.setOnAction(e->{;
      bookingMgr.DeleteBooking(customerId);
    });
    printAllBookingsBtn.setOnAction(e->{
      bookingMgr.printAllBookings(customerId);
    });
    printAllFlightsBtn.setOnAction(e->{
      flightMgr.printAllFlights();
    });
    backBtn.setOnAction(e->{
      stage.hide();
      RunCustomerMenu();
    });
  }

  private void RunFlightMenu(int adminId) {
    Stage stage = gui.InsertStage("Flight Menu");
    Scene scene = gui.InsertScene(stage);
    Button addBtn = gui.InsertButton(scene, "Add Flight");
    Button editBtn = gui.InsertButton(scene, "Edit Flight");
    Button deleteBtn = gui.InsertButton(scene, "Delete Flight");
    Button viewBtn = gui.InsertButton(scene, "View Flights");
    Button searchBtn = gui.InsertButton(scene, "Search Flights");
    Button backBtn = gui.InsertButton(scene, "Back");
    stage.show();
    addBtn.setOnAction(e->{
      try {
        flightMgr.addFlight(adminId);
      } catch (Exception exception) {
        exception.printStackTrace();
      }
    });
    editBtn.setOnAction(e->{
      try {
        flightMgr.updateFlight(adminId);
      } catch (Exception exception) {
        exception.printStackTrace();
      }
    });
    deleteBtn.setOnAction(e->{;
      flightMgr.removeFlight();
    });
    viewBtn.setOnAction(e->{
      flightMgr.printAllFlights();
    });
    searchBtn.setOnAction(e->{
      flightMgr.search();
    });
    backBtn.setOnAction(e->{
      stage.hide();
      RunAdminMenu();
    });
  }

  public void RunFlightClassMenu() {
    Stage stage = gui.InsertStage("Customer Menu");
    Scene scene = gui.InsertScene(stage);
    Button addBtn = gui.InsertButton(scene, "Add Flight Class");
    Button deleteBtn = gui.InsertButton(scene, "Delete Flight Class");
    Button printAllBtn = gui.InsertButton(scene, "Print All Flight Classes");
    Button backBtn = gui.InsertButton(scene, "Back");
    stage.show();
    addBtn.setOnAction(e->{
      flightClassMgr.addFlightClass();
    });
    deleteBtn.setOnAction(e->{
      flightClassMgr.removeFlightClass();
    });
    printAllBtn.setOnAction(e->{
      flightClassMgr.printFlightClasses();
    });
    backBtn.setOnAction(e->{
      stage.hide();
      RunAdminMenu();
    });
  }

  public void RunCustomerMenu() {
    Stage stage = gui.InsertStage("Customer Menu");
    Scene scene = gui.InsertScene(stage);
    Button updateBtn = gui.InsertButton(scene, "Update profile");
    Button bookBtn = gui.InsertButton(scene, "Manage Books");
    Button deleteAccBtn = gui.InsertButton(scene, "Delete Account");
    Button logOutBtn = gui.InsertButton(scene, "Logout");
    stage.show();
    updateBtn.setOnAction(e->{
      customerMgr.updateProfile(customerMgr.getID());
    });
    bookBtn.setOnAction(e->{;
      stage.hide();
      RunBookingMenu(customerMgr.getID());
    });
    deleteAccBtn.setOnAction(e->{
      customerMgr.delete(customerMgr.getID());
      stage.hide();
      customerMgr = null;
      RunMainMenu();
    });
    logOutBtn.setOnAction(e->{
      stage.hide();
      customerMgr = null;
      RunMainMenu();
    });
  }

  private void RunAdminMenu() {
    Stage stage = gui.InsertStage("Admin Menu");
    Scene scene = gui.InsertScene(stage);
    Button updateBtn = gui.InsertButton(scene, "Update Profile");
    Button flightBtn = gui.InsertButton(scene, "Manage Flights");
    Button aircraftBtn = gui.InsertButton(scene, "Manage Aircraft");
    Button flightClassBtn = gui.InsertButton(scene, "Manage Flight Classes");
    Button deleteAccBtn = gui.InsertButton(scene, "Delete Account");
    Button logOutBtn = gui.InsertButton(scene, "Logout");
    stage.show();
    updateBtn.setOnAction(e->{
      adminMgr.updateProfile(adminMgr.getID());
    });
    flightBtn.setOnAction(e->{
      stage.hide();
      RunFlightMenu(adminMgr.getID());
    });
    aircraftBtn.setOnAction(e->{
      stage.hide();
      RunAircraftMenu();
    });
    flightClassBtn.setOnAction(e->{
      stage.hide();
      RunFlightClassMenu();
    });
    deleteAccBtn.setOnAction(e->{
      adminMgr.delete(adminMgr.getID());
      stage.hide();
      adminMgr = null;
      RunMainMenu();
    });
    logOutBtn.setOnAction(e->{
      stage.hide();
      adminMgr = null;
      RunMainMenu();
    });
  }

  public void RunMainMenu() {
    Stage stage = gui.InsertStage("Main Menu");
    Scene scene = gui.InsertScene(stage);
    Button hiddenLoginCustomerBtn = new Button();
    Button loginCustomerBtn = gui.InsertButton(scene, "Login Customer");
    Button hiddenLoginAdminBtn = new Button();
    Button loginAdminBtn = gui.InsertButton(scene, "Login Admin");
    Button RegisterCustomer = gui.InsertButton(scene, "Register Customer");
    Button RegisterAdmin = gui.InsertButton(scene, "Register Admin");
    Button exit = gui.InsertButton(scene, "Exit");
    stage.show();
    hiddenLoginCustomerBtn.setOnAction(e -> {
      stage.hide();
      RunCustomerMenu();
    });
    loginCustomerBtn.setOnAction(e -> {
      customerMgr = new Customer();
      customerMgr.login(hiddenLoginCustomerBtn);
    });
    hiddenLoginAdminBtn.setOnAction(e -> {
      stage.hide();
      RunAdminMenu();
    });
    loginAdminBtn.setOnAction(e->{
      adminMgr = new Admin();
      adminMgr.login(hiddenLoginAdminBtn);
    });
    RegisterCustomer.setOnAction(e->{
      customerMgr = new Customer();
      customerMgr.Register();
      customerMgr = null;
    });
    RegisterAdmin.setOnAction(e->{
      adminMgr = new Admin();
      adminMgr.Register();
      adminMgr = null;
    });
    exit.setOnAction(e->{
      stage.hide();
    });
  }


  @Override
  public void start(Stage Pstage) throws Exception {
    RunMainMenu();
  }

  public static void main(String[] args) {
    launch();
  }

}
