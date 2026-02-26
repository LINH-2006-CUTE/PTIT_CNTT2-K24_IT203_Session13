package demo.bai1;

import java.util.Scanner;

public class Fruit {
    private String name;

    public Fruit(String name) {
        // khởi tạo đối tượng với tên
        this.name = name;
    }

    // lấy tên đối tượng
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Fruit{name='" + name + "'}";
    }
}
