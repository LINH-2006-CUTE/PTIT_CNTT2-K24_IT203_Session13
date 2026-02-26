package bai2;

import java.util.Scanner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Medicine {

    public static List<String> getUniqueSortedMedicines(List<String> medicineList) {
        List<String> list = new ArrayList<>();
        for (String medicine : medicineList) {
            if (!list.contains(medicine)) {
                list.add(medicine);
            }
        }

        Collections.sort(list);
        return list;
    }

    public static void main(String[] args) {
        List<String> medicineList = new ArrayList<>();
        medicineList.add("Paracetamol");
        medicineList.add("Ibuprofen");
        medicineList.add("Panadol");
        medicineList.add("Paracetamol");
        medicineList.add("Aspirin");
        medicineList.add("Ibuprofen");

        System.out.println("Danh sách thuốc ban đầu: " + medicineList);

        List<String> uniqueSortedList = getUniqueSortedMedicines(medicineList);

        System.out.println("Danh sách thuốc không trùng và được sắp xếp:" + uniqueSortedList);
    }
}