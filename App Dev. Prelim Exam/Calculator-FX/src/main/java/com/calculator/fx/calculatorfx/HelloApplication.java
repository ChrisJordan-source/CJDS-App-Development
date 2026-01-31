package com.calculator.fx.calculatorfx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    private TextField display;
    private String operator;
    private double firstNumber;
    private boolean isOperatorClicked;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Calculator");

        display = new TextField();
        display.setEditable(false);
        display.setFont(Font.font("Segoe UI Symbol", 40));
        display.setAlignment(Pos.CENTER_RIGHT);

        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setPadding(new Insets(10));
        grid.setAlignment(Pos.CENTER);

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        int row = 0, col = 0;
        for (String text : buttons) {
            Button btn = new Button(text);
            btn.setFont(Font.font("Segoe UI Symbol", 40));
            btn.setPrefWidth(100);
            btn.setPrefHeight(100);
            btn.setOnAction(e -> handleButtonClick(text));
            grid.add(btn, col, row);
            col++;
            if (col > 3) {
                col = 0;
                row++;
            }
        }

        VBox root = new VBox(10, display, grid);
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 480, 480);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void handleButtonClick(String command) {
        try {
            if (command.matches("\\d")) { // Number clicked
                if (isOperatorClicked) {
                    display.clear();
                    isOperatorClicked = false;
                }
                display.setText(display.getText() + command);
            } else if (command.matches("[+\\-*/]")) { // Operator clicked
                firstNumber = Double.parseDouble(display.getText());
                operator = command;
                isOperatorClicked = true;
            } else if (command.equals("=")) { // Equals clicked
                double secondNumber = Double.parseDouble(display.getText());
                double result = calculate(firstNumber, secondNumber, operator);
                display.setText(String.valueOf(result));
            } else if (command.equals("C")) { // Clear
                display.clear();
                firstNumber = 0;
                operator = null;
                isOperatorClicked = false;
            }
        } catch (NumberFormatException ex) {
            display.setText("Syntax ERROR");
        } catch (ArithmeticException ex) {
            display.setText("Math ERROR");
        }
    }

    private double calculate(double num1, double num2, String op) {
        switch (op) {
            case "+":
                return num1 + num2;
            case "-":
                return num1 - num2;
            case "*":
                return num1 * num2;
            case "/":
                if (num2 == 0) throw new ArithmeticException("Division by Zero");
                return num1 / num2;
            default:
                return 0;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}