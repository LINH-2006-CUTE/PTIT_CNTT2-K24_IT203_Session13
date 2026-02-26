package demo.bai1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FruitList {
    public static void main(String[] args) {
// sử dụng Generic<> để thêm fruit vào danh sách
        List<Fruit> fruits = new ArrayList<>();
        // Them  doi tuong vao danh sach
        fruits.add(new Fruit("Chuoi"));
        fruits.add(new Fruit("Tao"));
        fruits.add(new Fruit("Buoi"));

        System.out.println("Danh sach trai cay:" + fruits);
    }
}