package org.example.studytracker.Helpers;

import org.example.studytracker.Scenes.TasksScene;

public class SceneHelper {
    private static TasksScene tasksScene = new TasksScene();

    public static TasksScene getTasksScene() {
        return tasksScene;
    }
    public static void setTasksScene(TasksScene tasksScene) {
        SceneHelper.tasksScene = tasksScene;
    }
}
