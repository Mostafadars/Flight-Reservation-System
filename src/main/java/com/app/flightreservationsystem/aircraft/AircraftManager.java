package com.app.flightreservationsystem.aircraft;

import com.app.flightreservationsystem.booking.BookingManager;
import com.app.flightreservationsystem.db.DbExe;
import com.app.flightreservationsystem.flight.FlightManager;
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
public class AircraftManager extends Application{
  private DbExe dbExe;

  private static GuiApi app;

  public AircraftManager() {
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

  public void addAircraft() {
    Scanner scanner = new Scanner(System.in);
    Stage stage = app.InsertStage("Add Aircraft");
    Scene scene = app.InsertScene(stage);

    TextField inModel = app.InsertTextField(scene, "Aircraft Model:");
    TextField inType = app.InsertTextField(scene,"Aircraft Type:");
    TextField inSeats = app.InsertTextField(scene,"Aircraft Seats:");

    Button submit = app.InsertButton(scene, "Submit");
    app.ShowStage(stage);
    submit.setOnMouseClicked(e -> {
      String model = app.GetInputFromField(inModel);
      String type = app.GetInputFromField(inType);
      String seats = app.GetInputFromField(inSeats);

      if (model.isEmpty() || type.isEmpty() || seats.isEmpty()) {
        showErrorPopup("ERROR", "ERROR: Fill All Fields With Inputs");
      }
      else
      {
        int SeatsInt = Integer.parseInt(app.GetInputFromField(inSeats));
        String query = "INSERT INTO Aircraft (seats, model, type)Values (" + SeatsInt + ", '" + model + "', '" + type + "')";
        showErrorPopup("Success","Aircraft Added Successfully");
        dbExe.ddlExe(query);
      }

    });

  }

  public Vector<Vector<String>> getAllAircrafts() {
    String query = "SELECT * FROM Aircraft";
    return dbExe.dmlExe(query);
  }

  public static void showErrorPopup(String nameOfPopUp, String errorMessage) {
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

  public void printAllAircrafts() {
    Vector<Vector<String>> Aircrafts = getAllAircrafts();
    if (Aircrafts.isEmpty()) {
      showErrorPopup("Error","No Aircarfts found");
    } else {
      Stage stage = app.CreateWindow("All Aircrafts", 400, 300);
      VBox layout = new VBox(10);
      layout.setAlignment(Pos.CENTER);
      layout.setPadding(new Insets(10));

      TextArea textArea = new TextArea();
      textArea.setEditable(false);
      textArea.setPrefRowCount(20);
      for (Vector<String> Aircarft : Aircrafts) {
        textArea.appendText("ID: " + Aircarft.get(0)+ "\n");
        textArea.appendText("Model: " + Aircarft.get(1)+ "\n");
        textArea.appendText("Type: " + Aircarft.get(2)+ "\n");
        textArea.appendText("Seats: " + Aircarft.get(3)+ "\n");
        textArea.appendText("---------------------------------------");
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

  public void removeAircraft() {
    Scanner scanner = new Scanner(System.in);

    Stage stage = app.CreateWindow("remove aircraft", 700, 700);
    Scene scene = app.InsertScene(stage);

    TextField inAircraftId = app.InsertTextField(scene, "Aircrafts ID:");
    Button submit = app.InsertButton(scene, "Remove");
    app.ShowStage(stage);

    submit.setOnMouseClicked(e -> {
      int id = Integer.parseInt(app.GetInputFromField(inAircraftId));
      String query = "DELETE FROM Aircraft WHERE id = " + id;
      showErrorPopup("Success", "Aircraft Removed Successfully");
      dbExe.ddlExe(query);
    });

  }


  public boolean Aircraft_Exist(int AircraftID)
  {
    String query = "SELECT * FROM Aircraft WHERE ID = "+ AircraftID;
    Vector<Vector<String>> aircrafts = dbExe.dmlExe(query);
    return (!aircrafts.isEmpty());
  }


  public void updateSeats() {
    Scanner scanner = new Scanner(System.in);
    Stage stage = app.CreateWindow("Update Seats", 700, 700);
    Scene scene = app.InsertScene(stage);
    TextField inAircraftId = app.InsertTextField(scene, "Aircraft ID:");
    Button submit = app.InsertButton(scene, "Submit");
    app.ShowStage(stage);

    submit.setOnMouseClicked(e -> {
      int AircraftId = Integer.parseInt(app.GetInputFromField(inAircraftId));
      if(!Aircraft_Exist(AircraftId))
      {
        showErrorPopup("ERROR", "No Aircraft with this id");
      }
      else
      {
        Stage stage2 = app.CreateWindow("Add new seats", 700, 700);
        Scene scene2 = app.InsertScene(stage2);
        TextField inSeats= app.InsertTextField(scene2, "Aircrafts New seats:");
        Button submit2 = app.InsertButton(scene2, "Submit");
        app.ShowStage(stage2);

        submit2.setOnMouseClicked(g -> {
          String seats1 = app.GetInputFromField(inSeats);
          if (seats1.isEmpty())
          {
            showErrorPopup("ERROR", "ERROR: Fill All Fields With Inputs");
          }
          else
          {
            int SeatsInt = Integer.parseInt(app.GetInputFromField(inSeats));
            String query = "UPDATE Aircraft SET seats = " +SeatsInt+ "WHERE id = "+ AircraftId;
            dbExe.ddlExe(query);
            showErrorPopup("Success", "number of seats Updated Successfully");
          }
        });


      }
    });

  }

  public void updateModel() {
    Scanner scanner = new Scanner(System.in);
    Stage stage = app.CreateWindow("Update Model", 700, 700);
    Scene scene = app.InsertScene(stage);
    TextField inAircraftId = app.InsertTextField(scene, "Aircraft ID:");
    Button submit = app.InsertButton(scene, "Submit");
    app.ShowStage(stage);

    submit.setOnMouseClicked(e -> {
      int AircraftId = Integer.parseInt(app.GetInputFromField(inAircraftId));
      if(!Aircraft_Exist(AircraftId))
      {
        showErrorPopup("ERROR", "No Aircraft with this id");
      }
      else
      {
        Stage stage2 = app.CreateWindow("Add new model", 700, 700);
        Scene scene2 = app.InsertScene(stage2);
        TextField inModel= app.InsertTextField(scene2, "Aircraft New model:");
        Button submit2 = app.InsertButton(scene2, "Submit");
        app.ShowStage(stage2);

        submit2.setOnMouseClicked(g -> {
          String Model1 = app.GetInputFromField(inModel);
          if (Model1.isEmpty())
          {
            showErrorPopup("ERROR", "ERROR: Fill All Fields With Inputs");
          }
          else
          {
            String ModelStr = app.GetInputFromField(inModel);
            String query = "UPDATE Aircraft SET model =  '" +ModelStr+ "' WHERE id = "+ AircraftId;
            dbExe.ddlExe(query);
            showErrorPopup("Success", "model Updated Successfully");
          }
        });


      }
    });

  }


  public void updateType() {
    Scanner scanner = new Scanner(System.in);
    Stage stage = app.CreateWindow("Update Type", 700, 700);
    Scene scene = app.InsertScene(stage);
    TextField inAircraftId = app.InsertTextField(scene, "Aircraft ID:");
    Button submit = app.InsertButton(scene, "Submit");
    app.ShowStage(stage);

    submit.setOnMouseClicked(e -> {
      int AircraftId = Integer.parseInt(app.GetInputFromField(inAircraftId));
      if(!Aircraft_Exist(AircraftId))
      {
        showErrorPopup("ERROR", "No Aircraft with this id");
      }
      else
      {
        Stage stage2 = app.CreateWindow("Add new model", 700, 700);
        Scene scene2 = app.InsertScene(stage2);
        TextField inType= app.InsertTextField(scene2, "Aircraft New Type:");
        Button submit2 = app.InsertButton(scene2, "Submit");
        app.ShowStage(stage2);

        submit2.setOnMouseClicked(g -> {
          String Type1 = app.GetInputFromField(inType);
          if (Type1.isEmpty())
          {
            showErrorPopup("ERROR", "ERROR: Fill All Fields With Inputs");
          }
          else
          {
            String TypeStr = app.GetInputFromField(inType);
            String query = "UPDATE Aircraft SET type =  '" +TypeStr+ "' WHERE id = "+ AircraftId;
            dbExe.ddlExe(query);
            showErrorPopup("Success", "type Updated Successfully");
          }
        });


      }
    });

  }




  public static void main(String[] args) {
    launch(args);
  }
  public void runApp() throws ParseException {
    AircraftManager aircraftManager = new AircraftManager();
    //aircraftManager.printAllAircrafts();
    //aircraftManager.removeAircraft();
    //aircraftManager.addAircraft();
    //aircraftManager.updateSeats();
    //aircraftManager.updateModel();
    aircraftManager.updateType();

  }

}