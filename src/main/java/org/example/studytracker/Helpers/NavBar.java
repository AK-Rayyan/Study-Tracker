package org.example.studytracker.Helpers;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class NavBar extends VBox {

    public NavBar() {

        Text graphs = new Text("Graphs");
        graphs.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        Text assignments = new Text("Assignments");
        assignments.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        Text home = new Text("Home");
        home.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        Text signOut = new Text("Sign Out");
        signOut.setFont(Font.font("Arial", FontWeight.BOLD, 15));

        ImageView settingsIV = new ImageView(new Image("settings.jpg"));
        settingsIV.setFitHeight(45);
        settingsIV.setPreserveRatio(true);



        this.getChildren().addAll(home, graphs, assignments, settingsIV, signOut);

        this.setSpacing(100);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(0,0,0,25));


    }

}
