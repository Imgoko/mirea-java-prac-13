package ru.mirea.pr13;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Sorting {
    public static <T extends Comparable<? super T>> void insertionSort(T[] items) {
        for (int i = 1; i < items.length; i++) {
            T current = items[i];
            int j = i;
            while (j > 0 && current.compareTo(items[j - 1]) < 0) {
                items[j] = items[j - 1];
                j--;
            }
            items[j] = current;
        }
    }

    public static <T> void quickSort(List<T> items, Comparator<? super T> order) {
        quickSort(items, 0, items.size() - 1, order);
    }

    private static <T> void quickSort(List<T> items, int left, int right, Comparator<? super T> order) {
        if (left >= right) return;
        T pivot = items.get(left + (right - left) / 2);
        int i = left;
        int j = right;
        while (i <= j) {
            while (order.compare(items.get(i), pivot) < 0) i++;
            while (order.compare(items.get(j), pivot) > 0) j--;
            if (i <= j) {
                Collections.swap(items, i, j);
                i++;
                j--;
            }
        }
        quickSort(items, left, j, order);
        quickSort(items, i, right, order);
    }

    public static <T extends Comparable<? super T>> List<T> combineAndSort(List<T> first, List<T> second) {
        List<T> combined = new ArrayList<>(first);
        combined.addAll(second);
        return mergeSort(combined);
    }

    private static <T extends Comparable<? super T>> List<T> mergeSort(List<T> items) {
        if (items.size() < 2) return items;
        int middle = items.size() / 2;
        List<T> left = mergeSort(items.subList(0, middle));
        List<T> right = mergeSort(items.subList(middle, items.size()));
        List<T> result = new ArrayList<>(items.size());
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }
        result.addAll(left.subList(i, left.size()));
        result.addAll(right.subList(j, right.size()));
        return result;
    }
}
