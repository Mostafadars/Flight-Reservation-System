package com.app.flightreservationsystem.flight;

import com.app.flightreservationsystem.db.DbExe;
import com.app.flightreservationsystem.gui.GuiApi;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.text.ParseException;
import java.util.Date;
import java.util.Scanner;
import java.util.Vector;
import java.text.SimpleDateFormat;
import javafx.application.Application;
import org.w3c.dom.Text;

public class FlightManager extends Application {
  private DbExe dbExe;
  private GuiApi app;

  public FlightManager() {
    this.dbExe = new DbExe();
    this.app = new GuiApi();
  }

  @Override
  public void start(Stage stage) throws Exception {
    runApp();
  }

  public void setDbExe(DbExe dbExe) {
    this.dbExe = dbExe;
  }

  public DbExe getDbExe() {
    return dbExe;
  }

  public void showErrorPopup(String nameOfPopUp, String errorMessage) {
    Stage popupStage = new Stage();
    popupStage.initModality(Modality.APPLICATION_MODAL);
    popupStage.setTitle(nameOfPopUp);
    popupStage.setMinWidth(250);

    Label errorLabel = new Label(errorMessage);
    Button closeButton = new Button("Close");
    closeButton.setOnAction(e -> popupStage.close());

    VBox layout = new VBox(10);
    layout.getChildren().addAll(errorLabel, closeButton);
    layout.setAlignment(Pos.CENTER);

    Scene scene = new Scene(layout);
    popupStage.setScene(scene);
    popupStage.showAndWait();
  }

  public void addFlight(int adminId) throws ParseException {
    Scanner scanner = new Scanner(System.in);
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    Stage stage = app.InsertStage("Add Flight");
    Scene scene = app.InsertScene(stage);


    TextField inSrc = app.InsertTextField(scene, "Flight Source:");
    TextField inDest = app.InsertTextField(scene, "Flight Destination:");
    TextField inAircraftId = app.InsertTextField(scene,"Aircraft ID:");
    TextField inPrice = app.InsertTextField(scene,"Price:");
    TextField inDepartureDate = app.InsertTextField(scene, "Departure Date ,format(dd/mm/yyyy):");
    TextField inArrivalDate = app.InsertTextField(scene, "Arrival Date ,format(dd/mm/yyyy):");
    TextField inSeats = app.InsertTextField(scene, "Num Of Seats:");
    TextField inRemSeats = app.InsertTextField(scene, "Remaining Seats:");
    TextField inClassId = app.InsertTextField(scene, "Class ID:");
    Button submit = app.InsertButton(scene, "Submit");
    app.ShowStage(stage);
    submit.setOnAction(e -> {
      String src = app.GetInputFromField(inSrc);
      String dest = app.GetInputFromField(inDest);
      String aircraftId1 = app.GetInputFromField(inAircraftId);
      String price1 = app.GetInputFromField(inPrice);
      String departureDate = app.GetInputFromField(inDepartureDate);
      String arrivalDate = app.GetInputFromField(inArrivalDate);
      String seats1 = app.GetInputFromField(inSeats);
      String remSeats1 = app.GetInputFromField(inRemSeats);
      String classId1 = app.GetInputFromField(inClassId);
      int seats = 0, remSeats = 0, classId = 0, aircraftId = 0;
      double price = 0;
      try {
        seats = Integer.parseInt(app.GetInputFromField(inSeats));
        remSeats = Integer.parseInt(app.GetInputFromField(inRemSeats));
        classId = Integer.parseInt(app.GetInputFromField(inClassId));
        aircraftId = Integer.parseInt(app.GetInputFromField(inAircraftId));
        price = Double.parseDouble(app.GetInputFromField(inPrice));
      } catch (NumberFormatException ex) {
        showErrorPopup("ERROR", "ERROR: Invalid Input");
        return;
      } catch (NullPointerException ex) {
        showErrorPopup("ERROR", "ERROR: Invalid Input");
        return;
      }
      if (src.isEmpty() || dest.isEmpty() || aircraftId1.isEmpty() || price1.isEmpty() || departureDate.isEmpty() || arrivalDate.isEmpty() || seats1.isEmpty() || remSeats1.isEmpty() || classId1.isEmpty()) {
        showErrorPopup("ERROR", "ERROR: Fill All Fields With Inputs");
        return;
      } else if (dbExe.dmlExe("Select id FROM FlightClass Where id = " + classId1).isEmpty()) {
        showErrorPopup("ERROR", "ERROR: Class ID Not Found");
        return;
      } else if (dbExe.dmlExe("Select id FROM Aircraft Where id = " + aircraftId1).isEmpty()) {
        showErrorPopup("ERROR", "ERROR: Aircraft ID Not Found");
        return;
      } else if (seats > Integer.parseInt(dbExe.dmlExe("Select seats from Aircraft Where id = " + aircraftId + ";").get(0).get(0))) {
        showErrorPopup("ERROR", "ERROR: Seats Cannot Be More Than Aircraft Seats");
        return;
      } else if (remSeats > seats) {
        showErrorPopup("ERROR", "ERROR: Remaining Seats Cannot Be More Than Seats");
        return;
      }
      Date inputDate1;
      try {
        inputDate1 = dateFormat.parse(departureDate);
      } catch (ParseException ex) {
        throw new RuntimeException(ex);
      }
      java.sql.Date sqlDatedepart = new java.sql.Date(inputDate1.getTime());

      Date inputDate2;
      try {
        inputDate2 = dateFormat.parse(arrivalDate);
      } catch (ParseException ex) {
        throw new RuntimeException(ex);
      }
      java.sql.Date sqlDatearrive = new java.sql.Date(inputDate2.getTime());
      String query = "INSERT INTO flight (src, dest, aircraftId, price, departure, arrival, seats, remSeats, classId, adminId) " +
              "VALUES ('" + src + "', '" + dest + "', " +
              aircraftId + ", " + price + ", '" + sqlDatedepart + "', '" +
              sqlDatearrive + "', " + seats + ", " + remSeats + ", " + classId + ", " +
              adminId + ")";
      showErrorPopup("Success","Flight Added Successfully");
      dbExe.ddlExe(query);
      stage.close();
    });

  }


  public void updateFlight(int adminId) throws ParseException {

    Scanner scanner = new Scanner(System.in);
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

    Stage stage = app.CreateWindow("Update Flight", 700, 700);
    Scene scene = app.InsertScene(stage);
    TextField inFlightId = app.InsertTextField(scene, "Flight ID:");
    Button submit = app.InsertButton(scene, "Submit");
    app.ShowStage(stage);

    submit.setOnAction(e -> {
      if (app.GetInputFromField(inFlightId).isEmpty()) {
        showErrorPopup("ERROR", "ERROR: Fill All Fields With Inputs");
        return;
      }
      int flightId = Integer.parseInt(app.GetInputFromField(inFlightId));
      String checkQuery = "SELECT src, dest, aircraftId, price, departure, arrival, seats, remSeats, classId FROM flight WHERE id = " + flightId;
      Vector<Vector<String>> flightData = dbExe.dmlExe(checkQuery);
      if (flightData.isEmpty()) {
        showErrorPopup("ERROR", "No Flights Found");
        return;
      }
      Stage stage2 = app.CreateWindow("Add Flight", 700, 700);
      Scene scene2 = app.InsertScene(stage2);
      TextField inSrc = app.InsertTextField(scene2, "Flight Source:");
      TextField inDest = app.InsertTextField(scene2,"Flight Source:");
      TextField inAircraftId = app.InsertTextField(scene2, "Aircraft ID:");
      TextField inPrice = app.InsertTextField(scene2, "Price:");
      TextField inDepartureDate = app.InsertTextField(scene2, "Departure Date ,format(dd/mm/yyyy):");
      TextField inArrivalDate = app.InsertTextField(scene2,"Arrival Date ,format(dd/mm/yyyy):");
      TextField inSeats = app.InsertTextField(scene2, "Num Of Seats:");
      TextField inRemSeats = app.InsertTextField(scene2,"Remaining Seats:");
      TextField inClassId = app.InsertTextField(scene2,"Class ID:");
      Button submit2 = app.InsertButton(scene2, "Submit");
      inSrc.setText(flightData.get(0).get(0));
      inDest.setText(flightData.get(0).get(1));
      inAircraftId.setText(flightData.get(0).get(2));
      inPrice.setText(flightData.get(0).get(3));
      inDepartureDate.setText(flightData.get(0).get(4));
      inArrivalDate.setText(flightData.get(0).get(5));
      inSeats.setText(flightData.get(0).get(6));
      inRemSeats.setText(flightData.get(0).get(7));
      inClassId.setText(flightData.get(0).get(8));
      stage.hide();
      app.ShowStage(stage2);
      submit2.setOnAction(g -> {
        String src = app.GetInputFromField(inSrc);
        String dest = app.GetInputFromField(inDest);
        String aircraftId1 = app.GetInputFromField(inAircraftId);
        String price1 = app.GetInputFromField(inPrice);
        String departureDate = app.GetInputFromField(inDepartureDate);
        String arrivalDate = app.GetInputFromField(inArrivalDate);
        String seats1 = app.GetInputFromField(inSeats);
        String remSeats1 = app.GetInputFromField(inRemSeats);
        String classId1 = app.GetInputFromField(inClassId);
        int seats = 0, remSeats = 0, classId = 0, aircraftId = 0;
        double price = 0;
        try {
          seats = Integer.parseInt(app.GetInputFromField(inSeats));
          remSeats = Integer.parseInt(app.GetInputFromField(inRemSeats));
          classId = Integer.parseInt(app.GetInputFromField(inClassId));
          aircraftId = Integer.parseInt(app.GetInputFromField(inAircraftId));
          price = Double.parseDouble(app.GetInputFromField(inPrice));
        } catch (NumberFormatException ex) {
          showErrorPopup("ERROR", "ERROR: Invalid Input");
          return;
        } catch (NullPointerException ex) {
          showErrorPopup("ERROR", "ERROR: Invalid Input");
          return;
        }
        if (src.isEmpty() || dest.isEmpty() || aircraftId1.isEmpty() || price1.isEmpty() || departureDate.isEmpty() || arrivalDate.isEmpty() || seats1.isEmpty() || remSeats1.isEmpty() || classId1.isEmpty()) {
          showErrorPopup("ERROR", "ERROR: Fill All Fields With Inputs");
          return;
        } else if (dbExe.dmlExe("Select id FROM FlightClass Where id = " + classId1).isEmpty()) {
          showErrorPopup("ERROR", "ERROR: Class ID Not Found");
          return;
        } else if (dbExe.dmlExe("Select id FROM Aircraft Where id = " + aircraftId1).isEmpty()) {
          showErrorPopup("ERROR", "ERROR: Aircraft ID Not Found");
          return;
        } else if (seats > Integer.parseInt(dbExe.dmlExe("Select seats from Aircraft Where id = " + aircraftId + ";").get(0).get(0))) {
          showErrorPopup("ERROR", "ERROR: Seats Cannot Be More Than Aircraft Seats");
          return;
        } else if (remSeats > seats) {
          showErrorPopup("ERROR", "ERROR: Remaining Seats Cannot Be More Than Seats");
          return;
        }
        Date inputDate1;
        try {
          inputDate1 = dateFormat.parse(departureDate);
        } catch (ParseException ex) {
          throw new RuntimeException(ex);
        }
        java.sql.Date sqlDatedepart = new java.sql.Date(inputDate1.getTime());
        Date inputDate2;
        try {
          inputDate2 = dateFormat.parse(arrivalDate);
        } catch (ParseException ex) {
          throw new RuntimeException(ex);
        }
        java.sql.Date sqlDatearrive = new java.sql.Date(inputDate2.getTime());
        String query = "UPDATE flight SET src = '" + src + "', dest = '" + dest + "', aircraftId = " + aircraftId +
                ", price = " + price + ", departure = '" + sqlDatedepart + "', arrival = '" + sqlDatearrive +
                "', seats = " + seats + ", remSeats = " + remSeats + ", classId = " + classId + ", adminId = " +
                adminId + " WHERE id = " + flightId;

        dbExe.ddlExe(query);
        showErrorPopup("Success", "Flight Updated Successfully");
        stage2.hide();
      });
    });
  }


  public Vector<Vector<String>> getAllFlights() {
    String query = "SELECT * FROM flight";
    return dbExe.dmlExe(query);
  }


  public void printAllFlights() {
    Vector<Vector<String>> flights = getAllFlights();

    if (flights.isEmpty()) {
      showErrorPopup("No flights found", "No flights found in the database.");
    } else {
      Stage stage = app.CreateWindow("All Flights", 400, 300);

      VBox layout = new VBox(10);
      layout.setAlignment(Pos.CENTER);
      layout.setPadding(new Insets(10));

      TextArea textArea = new TextArea();
      textArea.setEditable(false);
      textArea.setPrefRowCount(20);

      for (Vector<String> flight : flights) {
        textArea.appendText("Flight ID: " + flight.get(0) + "\n");
        textArea.appendText("Aircraft ID: " + flight.get(1) + "\n");
        textArea.appendText("Class ID: " + flight.get(2) + "\n");
        textArea.appendText("Admin ID: " + flight.get(3) + "\n");
        textArea.appendText("Source: " + flight.get(4) + "\n");
        textArea.appendText("Destination: " + flight.get(5) + "\n");
        textArea.appendText("Departure Date: " + flight.get(6) + "\n");
        textArea.appendText("Arrival Date: " + flight.get(7) + "\n");
        textArea.appendText("Seats: " + flight.get(8) + "\n");
        textArea.appendText("Remaining Seats: " + flight.get(9) + "\n");
        textArea.appendText("Price: " + flight.get(10) + "\n");
        textArea.appendText("---------------------------------------------------");
        textArea.appendText("\n");
      }

      layout.getChildren().add(textArea);

      Button closeButton = new Button("Close");
      closeButton.setOnAction(e -> stage.close());

      layout.getChildren().add(closeButton);

      ScrollPane scrollPane = new ScrollPane(layout);
      scrollPane.setFitToWidth(true);
      scrollPane.setFitToHeight(true);

      Scene scene = new Scene(scrollPane);
      stage.setScene(scene);
      stage.show();
    }
  }


  public void search() {
    Scanner scanner = new Scanner(System.in);

    Stage stage = app.CreateWindow("Search", 500, 500);
    Scene scene = app.InsertScene(stage);

    TextField inSrc = app.InsertTextField(scene, "Flight Source:");
    TextField inDest = app.InsertTextField(scene, "Flight Source:");
    Button submit = app.InsertButton(scene, "Search");

    app.ShowStage(stage);

    submit.setOnAction(e -> {
      String source = app.GetInputFromField(inSrc);
      String destination = app.GetInputFromField(inDest);

      String query = "SELECT * FROM flight WHERE src = '" + source + "' AND dest = '" + destination + "'";
      Vector<Vector<String>> flights = dbExe.dmlExe(query);

      if (flights.isEmpty()) {
        showErrorPopup("No flights found", "No flights found in the database.");
      } else {
        Stage stage2 = app.CreateWindow("Search Result", 400, 300);

        VBox layout = new VBox(10);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(10));

        TextArea textArea = new TextArea();
        textArea.setEditable(false);
        textArea.setPrefRowCount(20);

        for (Vector<String> flight : flights) {
          textArea.appendText("Flight ID: " + flight.get(0) + "\n");
          textArea.appendText("Aircraft ID: " + flight.get(1) + "\n");
          textArea.appendText("Class ID: " + flight.get(2) + "\n");
          textArea.appendText("Admin ID: " + flight.get(3) + "\n");
          textArea.appendText("Source: " + flight.get(4) + "\n");
          textArea.appendText("Destination: " + flight.get(5) + "\n");
          textArea.appendText("Departure Date: " + flight.get(6) + "\n");
          textArea.appendText("Arrival Date: " + flight.get(7) + "\n");
          textArea.appendText("Seats: " + flight.get(8) + "\n");
          textArea.appendText("Remaining Seats: " + flight.get(9) + "\n");
          textArea.appendText("Price: " + flight.get(10) + "\n");
          textArea.appendText("---------------------------------------------------");
          textArea.appendText("\n");
        }

        layout.getChildren().add(textArea);

        Button closeButton = app.InsertButton(scene, "Close");
        closeButton.setOnAction(g -> stage2.close());

        layout.getChildren().add(closeButton);

        ScrollPane scrollPane = new ScrollPane(layout);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        Scene scene1 = new Scene(scrollPane);
        stage.setScene(scene1);
        stage.show();
      }
    });
  }


  public void removeFlight() {
    Scanner scanner = new Scanner(System.in);

    Stage stage = app.CreateWindow("Update Flight", 700, 700);
    Scene scene = app.InsertScene(stage);

    TextField inFlightId = app.InsertTextField(scene, "Flight ID:");
    Button submit = app.InsertButton(scene, "Remove");
    app.ShowStage(stage);

    submit.setOnAction(e -> {
      int id = 0;
      try {
        id = Integer.parseInt(app.GetInputFromField(inFlightId));
      } catch (NumberFormatException ex) {
        showErrorPopup("ERROR", "ERROR: Invalid Input");
        return;
      } catch (NullPointerException ex) {
        showErrorPopup("ERROR", "ERROR: Invalid Input");
        return;
      }
      if (dbExe.dmlExe("SELECT * FROM flight WHERE id = " + id).isEmpty()) {
        showErrorPopup("ERROR", "ERROR: Flight not found");
        return;
      }
      String query1 = "DELETE FROM CustomerBookings WHERE flightId = " + id;
      String query2 = "DELETE FROM flight WHERE id = " + id;

      showErrorPopup("Success", "Flight Removed Successfully");

      dbExe.ddlExe(query1);
      dbExe.ddlExe(query2);
    });

  }


  public static void main(String[] args) {
    // Launch the JavaFX application
    launch(args);
  }
  public void runApp() throws ParseException {
    FlightManager flightManager = new FlightManager(); // Aircraft Id : 17, class Id : 3, Admin Id : 1

   //flightManager.addFlight(2);
//    flightManager.updateFlight(1);
//    flightManager.removeFlight();
//    flightManager.search();
   flightManager.printAllFlights();
  }


}
