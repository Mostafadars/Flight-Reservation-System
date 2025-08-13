package com.app.flightreservationsystem.gui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.concurrent.Flow;


public class GuiApi {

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

  public Stage InsertStage(String title) {
    Stage stage = new Stage();
    stage.setTitle(title);
    return stage;
  }

  public Scene InsertScene(Stage stage) {
    FlowPane root = new FlowPane(20, 20);
    root.setAlignment(Pos.TOP_CENTER);
    root.setOrientation(javafx.geometry.Orientation.VERTICAL);
    Scene scene = new Scene(root);
    stage.setScene(scene);
    return scene;
  }

  public TextField InsertTextField(Scene scene, String label) {
    Label lbl = new Label(label);
    TextField textField = new TextField();
    FlowPane root = (FlowPane) scene.getRoot();
    root.getChildren().add(lbl);
    root.getChildren().add(textField);
    return textField;
  }

  public PasswordField InsertPasswordField(Scene scene, String label) {
    Label lbl = new Label(label);
    PasswordField passwordField = new PasswordField();
    FlowPane root = (FlowPane) scene.getRoot();
    root.getChildren().add(lbl);
    root.getChildren().add(passwordField);
    return passwordField;
  }

  public Button InsertButton(Scene scene, String value) {
    Button btn = new Button(value);
    FlowPane root = (FlowPane) scene.getRoot();
    root.getChildren().add(btn);
    return btn;
  }

  public void ShowStage(Stage stage) {
    stage.show();
  }

  int columnIndex = 0 , rowIndex = 0;
  private void AddToWin(Stage s, Button b) {
    GridPane gridPane = (GridPane) s.getScene().getRoot();
    gridPane.add(b, columnIndex, rowIndex);
    rowIndex++;
  }

  private void AddToWin(Stage s, Label l) {
    GridPane gridPane = (GridPane) s.getScene().getRoot();
    gridPane.add(l, columnIndex, rowIndex);
    columnIndex++;
  }

  private void AddToWin(Stage s, TextField input) {
    GridPane gridPane = (GridPane) s.getScene().getRoot();
    gridPane.add(input, columnIndex, rowIndex);
    rowIndex++;
  }

  private void AddToWin(Stage s, PasswordField pass) {
    GridPane gridPane = (GridPane) s.getScene().getRoot();
    gridPane.add(pass, columnIndex, rowIndex);
    rowIndex++;
  }


  public Stage CreateWindow()
  {
    Stage win = new Stage();
    GridPane gridPane = new GridPane();
    Scene scene = new Scene(gridPane);
    win.setScene(scene);
    return win;
  }

  public Stage CreateWindow(int width , int hight)
  {
    Stage win = new Stage();
    GridPane gridPane = new GridPane();
    Scene scene = new Scene(gridPane,width,hight);
    win.setScene(scene);
    return win;
  }
  public Stage CreateWindow(String title,int width , int hight)
  {
    Stage win = new Stage();
    GridPane gridPane = new GridPane();
    Scene scene = new Scene(gridPane,width,hight);
    win.setTitle(title);
    win.setScene(scene);
    return win;
  }
  public Button AddButton(Stage s, String txt)
  {
    Button btn = new Button(txt);
    AddToWin(s,btn);
    return btn;
  }

  public void ShowWindow(Stage s)
  {
    GridPane accessedGridPane = (GridPane) s.getScene().getRoot();
    accessedGridPane.setAlignment(Pos.CENTER);
    s.show();
  }
  public void HideWindow(Stage s)
  {
    s.hide();
  }
  public void AddLabel(Stage s,String txt)
  {
    Label lbl = new Label(txt);
    AddToWin(s,lbl);
  }

  public TextField AddTextInput(Stage s)
  {
    TextField txtIn = new TextField();
    AddToWin(s,txtIn);
    return txtIn;
  }

  public TextField InsertField(String msg, Stage stg) {
    Label label = new Label(msg);
    TextField txtIn = new TextField();
    AddToWin(stg, label);
    AddToWin(stg, txtIn);
    return txtIn;
  }

  public TextField AddTextInput(Stage s,String placeHolder)
  {
    TextField txtIn = new TextField(placeHolder);
    AddToWin(s,txtIn);
    return txtIn;
  }

  public PasswordField AddPassInput(Stage s)
  {
    PasswordField passIn = new PasswordField();
    AddToWin(s,passIn);
    return passIn;
  }


  public void MoveToWindowAfterClick(Button btn , Stage target)
  {
    btn.setOnAction(e-> {
          Scene scene = btn.getScene();
          Stage stage = (Stage) scene.getWindow();
          stage.hide();
          target.show();
        }
    );
  }

  public void OpenToWindowAfterClick(Button btn , Stage target)
  {
    btn.setOnAction(e-> target.show());
  }
  public String  GetInputFromField(TextField textField)
  {
    return textField.getCharacters().toString();
  }
  public String  GetInputFromField(PasswordField passwordField)
  {
    return passwordField.getCharacters().toString();
  }


}

