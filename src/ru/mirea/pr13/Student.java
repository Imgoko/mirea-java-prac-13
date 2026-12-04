package ru.mirea.pr13;

public record Student(int iDNumber, String name, int finalScore) implements Comparable<Student> {
    // Естественный порядок студентов — по номеру зачётной книжки.
    @Override
    public int compareTo(Student other) {
        return Integer.compare(iDNumber, other.iDNumber);
    }

    @Override
    public String toString() {
        return String.format("%s (№%d, балл %d)", name, iDNumber, finalScore);
    }
}
