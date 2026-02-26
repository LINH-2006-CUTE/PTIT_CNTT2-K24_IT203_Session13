package btth.baitap.model;

import java.util.Scanner;

public class Book {
    private int id;
    private String title;
    private String author;
    private String categoryId;

    public void displayData() {
        System.out.println("|ID: %5d | Author: %20s | Title: %20s | CategoryID: %10d |");
    }
}