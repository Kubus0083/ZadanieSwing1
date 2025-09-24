package com.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //to pierwsze i 3
        MyFrame mf = new MyFrame();
        //layouty 1
        MyFrame2 mf2 = new MyFrame2();
        //layout grid
        MyFrame3 mf3 = new MyFrame3();
        //malowanie
        ObrazPanel op = new ObrazPanel();
        //obrazkir jak robiem w domu to przestao dziaać a nic nie zmieniaem
        //ObrazFrame of = new ObrazFrame();
        //przycisk kolory
        MyFrame4 mf4 = new MyFrame4();
        //sketetne haslo
        KeyTest kt = new KeyTest();
        //rysowanie kropkami
        MouseFrame mof = new MouseFrame();
        //myszka zglasa się w konsoli
        MouseFrame2 mof2 = new MouseFrame2();
        //prostokąt rysowanie
        Myframe5 mf5 = new Myframe5();
        //html i logowanie
        TextFrame tf = new TextFrame();


    }
}
