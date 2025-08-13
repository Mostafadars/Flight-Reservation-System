module com.app.flightreservationsystem {
  requires javafx.controls;
  requires javafx.fxml;
  requires java.sql;

  opens com.app.flightreservationsystem to javafx.fxml;
  exports com.app.flightreservationsystem;
  exports com.app.flightreservationsystem.flight; // Add this line to export the flight package
  exports com.app.flightreservationsystem.users;
  exports com.app.flightreservationsystem.booking;
  exports com.app.flightreservationsystem.aircraft;
}
