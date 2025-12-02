package org.example.studytracker.Helpers;

import org.example.studytracker.Scenes.HomeScene;
import org.example.studytracker.Scenes.TasksScene;

public class SceneHelper {

    private static TasksScene tasksScene = new TasksScene();
    private static HomeScene homeScene = new HomeScene();

    public static TasksScene getTasksScene() {
        return tasksScene;
    }
    public static void setTasksScene(TasksScene tasksScene) {
        SceneHelper.tasksScene = tasksScene;
    }

    public static HomeScene getHomeScene() {
        return homeScene;
    }
    public static void setHomeScene(HomeScene homeScene) {
        SceneHelper.homeScene = homeScene;
    }
}
