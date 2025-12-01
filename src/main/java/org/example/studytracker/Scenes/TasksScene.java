package org.example.studytracker.Scenes;

import javafx.scene.Scene;
import org.example.studytracker.Helpers.SessionManager;
import org.example.studytracker.POJO.User;
import org.example.studytracker.Panes.TasksPane;

public class TasksScene extends Scene {
    public TasksScene() {
        super(new TasksPane(), 2560, 1440);
    }
}
