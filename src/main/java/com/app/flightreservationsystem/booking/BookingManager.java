package com.app.flightreservationsystem.booking;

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

public class BookingManager extends Application{
    private static DbExe dbExe;

    private static GuiApi app;

    public BookingManager() {
        this.dbExe = new DbExe();
        this.app = new GuiApi();
    }

    public void setDbExe(DbExe dbExe) {
        this.dbExe = dbExe;
    }

    @Override
    public void start(Stage stage) throws Exception {
        runApp();
    }

    public DbExe getDbExe() {
        return dbExe;
    }

    public static boolean Flight_Exist(int FlightId)
    {
        String query = "SELECT * FROM FLIGHT WHERE ID = "+ FlightId;
        Vector<Vector<String>> flights = dbExe.dmlExe(query);
        return (!flights.isEmpty());
    }

    public static boolean FlightExistInCb(int FlightId)
    {
        String query = "SELECT * FROM CustomerBookings WHERE flightId = "+ FlightId;
        Vector<Vector<String>> flights = dbExe.dmlExe(query); ;
        return (!flights.isEmpty());
    }


    public static boolean AvilableSeats(int FlightId)
    {
        String query = "SELECT * FROM FLIGHT WHERE ID = "+ FlightId + "AND remSeats >0";
        Vector<Vector<String>> flights ;
        flights = dbExe.dmlExe(query);
        return (!flights.isEmpty());
    }

    public static boolean IncreaseSeats(int FightId)
    {
        String query = "UPDATE Flight SET remSeats = remSeats + 1 WHERE id = " + FightId;
        return dbExe.ddlExe(query);
    }

    public static boolean DecreaseSeats(int FightId)
    {
        String query = "UPDATE Flight SET remSeats = remSeats - 1 WHERE id = " + FightId;
        return dbExe.ddlExe(query);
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

    static boolean booking_exist(int User_Id, int FlightId)
    {
        String query = "SELECT * FROM CustomerBookings WHERE flightId = "+ FlightId + "AND customerId = "+ User_Id;
        Vector<Vector<String>> bookings = dbExe.dmlExe(query); ;
        return (!bookings.isEmpty());
    }

    static boolean user_exist(int User_Id)
    {
        String query = "SELECT * FROM Customer WHERE id = "+ User_Id ;
        Vector<Vector<String>> users = dbExe.dmlExe(query); ;
        return (!users.isEmpty());
    }


    public static void Book(int UserId) {
        Scanner scanner = new Scanner(System.in);
        Stage stage = app.InsertStage("Book!");
        Scene scene = app.InsertScene(stage);
        TextField inFlightId = app.InsertTextField(scene, "Flight Id: ");
        Button submit = app.InsertButton(scene, "Submit");
        app.ShowStage(stage);

        submit.setOnMouseClicked(e -> {
            String FlightIdStr = app.GetInputFromField(inFlightId);
            if (FlightIdStr.isEmpty()) {
                showErrorPopup("ERROR", "ERROR: Fill All Fields With Inputs");
            }
            else
            {
                    int FlightIdInt = Integer.parseInt(app.GetInputFromField(inFlightId));
                    String query = "";
                    if(!Flight_Exist(FlightIdInt))
                    {
                        showErrorPopup("ERROR","No Flight with this id");
                    }
                    else if(!AvilableSeats(FlightIdInt))
                    {
                        showErrorPopup("ERROR","Sorry! No avilable seats for this flight");
                    }
                    else if(booking_exist(UserId,FlightIdInt))
                    {
                        showErrorPopup("ERROR","Sorry there is already booking with this id");
                    }
                    else if(!user_exist(UserId))
                    {
                        showErrorPopup("ERROR","Sorry there is no user in the system with this id");
                    }
                    else
                    {
                        query = "INSERT INTO CustomerBookings (customerId, flightId) Values (" + UserId +", " + FlightIdInt + ")";
                        DecreaseSeats(FlightIdInt);
                        showErrorPopup("SUCCES","Booking added Succesfully");
                    }
                    dbExe.ddlExe(query);
            }
        });

    }




    public static void DeleteBooking(int UserId) {
        Scanner scanner = new Scanner(System.in);
        Stage stage = app.InsertStage("Delete Booking!");
        Scene scene = app.InsertScene(stage);
        TextField inFlightId = app.InsertTextField(scene, "Flight Id: ");
        Button submit = app.InsertButton(scene, "Submit");
        app.ShowStage(stage);
        submit.setOnMouseClicked(e -> {
            String FlightIdStr = app.GetInputFromField(inFlightId);
            if (FlightIdStr.isEmpty()) {
                showErrorPopup("ERROR", "ERROR: Fill All Fields With Inputs");
            }
            else
            {
                int FlightIdInt = Integer.parseInt(app.GetInputFromField(inFlightId));
                String query = "";
                if(!Flight_Exist(FlightIdInt))
                {
                    showErrorPopup("ERROR","No Flight with this id");
                }
                else
                {
                    query = "DELETE FROM CustomerBookings WHERE customerId = " + UserId;
                    if(FlightExistInCb(FlightIdInt))
                    {
                        IncreaseSeats(FlightIdInt);
                        showErrorPopup("SUCCES","Booking deleted Succesfully");
                        dbExe.ddlExe(query);
                    }
                    else
                    {
                        showErrorPopup("ERROR","No Booking with this flight id");
                    }

                }
            }
        });

    }

    public static Vector<Vector<String>> getAllbookings(int CustomerId) {
        String query = "SELECT * FROM CustomerBookings WHERE customerId = " + CustomerId;
        return dbExe.dmlExe(query);
    }

    public static void printAllBookings(int CustomerId)
    {
        Vector<Vector<String>> bookings = getAllbookings(CustomerId);
        if (bookings.isEmpty()) {
            showErrorPopup("No bookings found", "No bookings found in the database.");
        }
        else
        {
            Stage stage = app.CreateWindow("All Bookings ", 400, 300);

            VBox layout = new VBox(10);
            layout.setAlignment(Pos.CENTER);
            layout.setPadding(new Insets(10));

            TextArea textArea = new TextArea();
            textArea.setEditable(false);
            textArea.setPrefRowCount(20);
            for (Vector<String> booking : bookings) {
                textArea.appendText("Flight ID: " + booking.get(1) + "\n");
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


    public static void main(String[] args) {
        launch(args);
    }

    public void runApp() throws ParseException {
        BookingManager bookingManager = new BookingManager();
         //BookingManager.DeleteBooking(1);
        //BookingManager.Book(2);
        BookingManager.printAllBookings(11);
    }

}