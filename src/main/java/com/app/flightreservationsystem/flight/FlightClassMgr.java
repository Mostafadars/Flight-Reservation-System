package com.app.flightreservationsystem.flight;

import com.app.flightreservationsystem.db.DbExe;
import com.app.flightreservationsystem.gui.GuiApi;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Vector;

public class FlightClassMgr {
  public void addFlightClass() {
    GuiApi gui = new GuiApi();
    Stage stage = gui.InsertStage("Add Flight Class");
    Scene scene = gui.InsertScene(stage);
    TextField name = gui.InsertTextField(scene, "Class Name");
    Button submit = gui.InsertButton(scene, "Submit");
    stage.show();
    submit.setOnAction(e->{
      String inName = name.getText();
      DbExe db = new DbExe();
      if (inName.isEmpty()) {
        gui.showErrorPopup("Error", "Please enter a name");
        return;
      } else if (!db.dmlExe("SELECT id FROM FlightClass WHERE name = '" + inName + "';").isEmpty()) {
        gui.showErrorPopup("Error", "Flight class already exists");
        return;
      }
      db.ddlExe("INSERT INTO FlightClass (name) VALUES ('" + inName + "')");
      gui.showErrorPopup("Success", "Flight class added successfully");
      stage.hide();
    });
  }

  public void removeFlightClass() {
    GuiApi gui = new GuiApi();
    Stage stage = gui.InsertStage("Remove Flight Class");
    Scene scene = gui.InsertScene(stage);
    TextField id = gui.InsertTextField(scene, "Class ID");
    Button submit = gui.InsertButton(scene, "Submit");
    stage.show();
    submit.setOnAction(e->{
      int classId = 0;
      try {
        classId = Integer.parseInt(id.getText());
      } catch (Exception ex) {
        gui.showErrorPopup("Error", "Please enter a valid ID");
        return;
      }
      DbExe db = new DbExe();
      if (db.dmlExe("SELECT id FROM FlightClass WHERE id = '" + classId + "';").isEmpty()) {
        gui.showErrorPopup("Error", "Flight class not found");
        return;
      }
      db.ddlExe("DELETE FROM FlightClass Where id = '" + classId + "';");
      gui.showErrorPopup("Success", "Flight class removed successfully");
      stage.hide();
    });
  }

  public void printFlightClasses() {
    GuiApi gui = new GuiApi();
    Stage stage = gui.CreateWindow("All Flight Classes", 400, 300);
    VBox layout = new VBox(10);
    layout.setAlignment(Pos.CENTER);
    layout.setPadding(new Insets(10));
    TextArea textArea = new TextArea();
    textArea.setEditable(false);
    textArea.setPrefRowCount(20);
    DbExe db = new DbExe();
    Vector<Vector<String>> flightClasses = db.dmlExe("SELECT id, name FROM FlightClass;");
    for (Vector<String> flightClass : flightClasses) {
      textArea.appendText("ID: " + flightClass.get(0) + "\n");
      textArea.appendText("Name: " + flightClass.get(1) + "\n");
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
