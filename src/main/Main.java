/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/*
package main;


import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 *
 * @author palin
 
public class Main extends Application {
    
   
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        
    /*
        Pane layout root node 
        // creating a Pane layout manager "root node"
        Pane pane = new Pane();
        
        // creating the leaf nodes, buttons 
        Button btn1 = new Button("Fuck Off");
        btn1.setLayoutX(40);
        btn1.setLayoutY(40);
        Button btn2 = new Button("Fuck you");
        btn2.setLayoutX(100); 
        btn2.setLayoutY(160); 
        Button btn3 = new Button("Fuck Me");
        btn3.setLayoutX(230);
        btn3.setLayoutY(230);
        
        // adding the leaf nodes to the root node
        pane.getChildren().addAll(btn1, btn2, btn3);
        
        // creating the scene 
        Scene scene = new Scene(pane, 400, 400, Color.RED);
        
        // Setting the scene to the stage 
        stage.setScene(scene);
        
        // setting the title 
        stage.setTitle("AL Mohami");
        
        // setting the icon 
        Image icon = new Image("/main/icon.png");
        stage.getIcons().add(icon);
        
      */
    /*
        // creating the buttons in the hbox 
        Button btn1 = new Button("Button 1");
        Button btn2 = new Button("Button 2");
        
        // creating the hbox 
        HBox hbox = new HBox(10);
        
        //assigning the buttons to the hbox 
        hbox.getChildren().addAll(btn1, btn2);
        
        // creating the buttons in the vbox 
        Button btn3 = new Button("Button 3");
        Button btn4 = new Button("Button 4");
        
        // test case 
        Button btn5 = new Button("Button 5");
        Button btn6 = new Button("Button 6");
        HBox hbox2 = new HBox(10);
        hbox2.getChildren().addAll(btn5, btn6);
        // creating the vbox and assigning the buttons to it 
        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(hbox2,btn3, btn4);
        
        // creat a text object 
        
        Text text = new Text();
        text.setText("Fucking Schedual");
        text.setX(130);
        text.setY(20);
        text.setFont(Font.font(22));
        
        
        // now we must creat the vbox that would contain the first two layout managers 
        
        VBox root = new VBox(20);
        root.getChildren().addAll(text, hbox, vbox);
        root.setLayoutX(100);
        root.setLayoutY(50);
    //    root.setStyle("-fx-border-color: red; -fx-border-width: 1;");
        root.setMaxSize(300, 300);
        root.setMinSize(300, 300);
        
    
    
        Button btn1 = new Button("Fuck you"); 
        Button btn2 = new Button("Drink beer");
        Button btn3 = new Button("Intercourse");
        Button btn4 = new Button("Drink beer");
        Button btn5 = new Button("Threesum");
        Button btn6 = new Button("Watch lesbians");
        Button btn7 = new Button("Fuck you");
        Button btn8 = new Button("Fuck you too");
        Button btn9 = new Button("Drink Beer");
        Button btn10 = new Button("Drink beeeeeer");
     
        Text text = new Text(); 
        text.setText("Fucking Scedual");
        text.setFont(Font.font("Arial",22));
       
        /*
        HBox sunday = new HBox(20);
        sunday.getChildren().addAll(createText("su"), btn1, btn2);
        HBox monday = new HBox(20); 
        monday.getChildren().addAll(createText("Mo"), btn3, btn4);
        HBox tusday = new HBox(20);
        tusday.getChildren().addAll(createText("Tu"), btn5, btn6); 
        HBox wensday = new HBox(20); 
        wensday.getChildren().addAll(createText("We"), btn7, btn8);
        HBox thursday = new HBox(20); 
        thursday.getChildren().addAll(createText("Th"), btn9, btn10);
        
        Line line = new Line();
        line.setStartX(231);
        line.setStartY(323);
        line.setEndX(333);
        line.setEndY(421);
        line.setStrokeWidth(4);
        
        
       
        VBox root = new VBox(15); 
        root.getChildren().addAll(text, sunday, monday, tusday, wensday, thursday, line); 
       // root.setLayoutX(100);
        
        
        BorderPane root = new BorderPane();
        root.setCenter(btn1);
        root.setLeft(btn2);
        root.setBottom(btn3);
        root.setRight(btn4);
        root.setTop(btn5); 
        btn1.setPrefSize(Double.MAX_VALUE, Double.MAX_VALUE);
        btn5.setPrefWidth(Double.MAX_VALUE);
        btn3.setPrefWidth(Double.MAX_VALUE);
        btn4.setPrefHeight(Double.MAX_VALUE);
        btn2.setPrefHeight(Double.MAX_VALUE);
        
        
        
       
        
        // creating the scene 
        Scene scene = new Scene(root, 600, 600);
        
        
        // Setting the scene to the stage 
        stage.setScene(scene);
        
        // setting the title 
        stage.setTitle("AL Mohami");
        
        // setting the icon 
        Image icon = new Image("/main/icon.png");
        stage.getIcons().add(icon);
        
        
    
        stage.show();
    }
    public Text createText(String value){
        Text t = new Text(value);
        return t;
        
    }
    
}
*/
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    private TextField display = new TextField("0");

    @Override
    public void start(Stage primaryStage) {

        BorderPane root = new BorderPane();

        // ===== TOP (Menu + Display) =====
        VBox topContainer = new VBox();

        MenuBar menuBar = new MenuBar();
        Menu fileMenu = new Menu("File");

        MenuItem aboutItem = new MenuItem("About");
        MenuItem closeItem = new MenuItem("Close");

        fileMenu.getItems().addAll(aboutItem, closeItem);
        menuBar.getMenus().add(fileMenu);

        display.setEditable(false);
        display.setPrefHeight(50);
        display.setStyle("-fx-font-size: 20px;");

        topContainer.getChildren().addAll(menuBar, display);
        root.setTop(topContainer);

        // ===== CENTER (Buttons Grid) =====
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        String[][] buttons = {
                {"7", "8", "9", "+", "C"},
                {"4", "5", "6", "-", "%"},
                {"1", "2", "3", "*", "="},
                {"0", "/", "", "", ""}
        };

        for (int row = 0; row < buttons.length; row++) {
            for (int col = 0; col < buttons[row].length; col++) {

                String text = buttons[row][col];
                if (text.isEmpty()) continue;

                Button btn = new Button(text);
                btn.setPrefSize(60, 60);

                btn.setOnAction(e -> handleInput(text));

                grid.add(btn, col, row);
            }
        }

        root.setCenter(grid);

        // ===== Menu Actions =====
        aboutItem.setOnAction(e -> openAboutWindow());
        closeItem.setOnAction(e -> primaryStage.close());

        Scene scene = new Scene(root, 350, 400);
        scene.getStylesheets().add("style.css");

        primaryStage.setTitle("Simple Calculator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // ===== Calculator Logic (Basic) =====
    private String current = "";
    private double num1 = 0;
    private String operator = "";

    private void handleInput(String value) {

        if ("0123456789".contains(value)) {
            current += value;
            display.setText(current);
        } else if ("+-*/%".contains(value)) {
            num1 = Double.parseDouble(display.getText());
            operator = value;
            current = "";
        } else if (value.equals("=")) {
            double num2 = Double.parseDouble(display.getText());
            double result = 0;

            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "/": result = num1 / num2; break;
                case "%": result = num1 % num2; break;
            }

            display.setText(String.valueOf(result));
            current = "";
        } else if (value.equals("C")) {
            current = "";
            display.setText("0");
        }
    }

    // ===== About Window =====
    private void openAboutWindow() {

        Stage aboutStage = new Stage();

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));

        Label title = new Label("Calculator");
        Label info = new Label("@2025 yourName. All rights reserved.\nVersion 1");

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> aboutStage.close());

        layout.getChildren().addAll(title, info, backBtn);

        Scene scene = new Scene(layout, 300, 250);
        scene.getStylesheets().add("style.css");

        aboutStage.setTitle("About Calculator");
        aboutStage.setScene(scene);
        aboutStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}