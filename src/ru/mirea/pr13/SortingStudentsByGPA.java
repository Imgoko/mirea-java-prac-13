package ru.mirea.pr13;

import java.util.Comparator;

public class SortingStudentsByGPA implements Comparator<Student> {
    @Override
    public int compare(Student first, Student second) {
        return Integer.compare(second.finalScore(), first.finalScore());
    }
}
