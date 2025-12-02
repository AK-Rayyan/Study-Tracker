package org.example.studytracker.DAOs;

import org.example.studytracker.POJO.Instructor;

public interface InstructorDAO {
    public void addInstructor(Instructor instructor);
    public Instructor getInstructor(String name);

    Instructor getInstructor(int id);
}
