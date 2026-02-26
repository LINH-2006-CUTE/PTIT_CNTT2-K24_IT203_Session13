package bai3;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class PatientsFinder {
    public static <T> List<T> findCommonPatients(List<T> listA, List<T> listB) {
        List<T> commonList = new ArrayList<>();

        for (T item : listA) {
            if (listB.contains(item) && !commonList.contains(item)) {
                commonList.add(item);
            }
        }
        return commonList;
    }

    public static void main(String[] args) {
        List<Integer> internalDept = new ArrayList<>();
        internalDept.add(101);
        internalDept.add(102);
        internalDept.add(105);

        List<Integer> externalDept = new ArrayList<>();
        externalDept.add(102);
        externalDept.add(105);
        externalDept.add(108);

        List<Integer> commonIntegerPatients = findCommonPatients(internalDept, externalDept);
        System.out.println("Case 1: " + commonIntegerPatients);

        List<String> internalBHYT = new ArrayList<>();
        internalBHYT.add("DN01");
        internalBHYT.add("DN02");
        internalBHYT.add("DN03");

        List<String> externalBHYT = new ArrayList<>();
        externalBHYT.add("DN02");
        externalBHYT.add("DN04");

        List<String> commonStringPatients = findCommonPatients(internalBHYT, externalBHYT);
        System.out.println("Case 2: " + commonStringPatients);
    }
}
