package org.example.studytracker.Scenes;

import javafx.scene.Parent;
import javafx.scene.Scene;
import org.example.studytracker.Panes.GraphsPane;

public class GraphsScene extends Scene {

    public GraphsScene() {
        super(new GraphsPane(),1024,720);
    }
}
