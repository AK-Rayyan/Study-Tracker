package org.example.studytracker.Scenes;

import javafx.scene.Scene;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Panes.HomePane;

public class HomeScene extends Scene {
    public HomeScene() {
        super(new HomePane(), 1024, 768);
    }
}
