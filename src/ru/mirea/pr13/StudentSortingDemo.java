package ru.mirea.pr13;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StudentSortingDemo {
    public static void main(String[] args) {
        List<Student> firstGroup = List.of(
                new Student(105, "Анна", 84), new Student(102, "Борис", 96),
                new Student(108, "Вера", 91));
        List<Student> secondGroup = List.of(
                new Student(107, "Глеб", 88), new Student(101, "Дарья", 96));
        System.out.println("Первая группа: " + firstGroup);

        Student[] students = firstGroup.toArray(new Student[0]);
        Sorting.insertionSort(students);
        System.out.println("Сортировка вставками по номеру: " + Arrays.toString(students));

        List<Student> ranking = new ArrayList<>(firstGroup);
        Sorting.quickSort(ranking, new SortingStudentsByGPA());
        System.out.println("Быстрая сортировка по убыванию балла: " + ranking);

        System.out.println("Вторая группа: " + secondGroup);
        System.out.println("Обе группы по номеру (сортировка слиянием): "
                + Sorting.combineAndSort(firstGroup, secondGroup));
    }
}
