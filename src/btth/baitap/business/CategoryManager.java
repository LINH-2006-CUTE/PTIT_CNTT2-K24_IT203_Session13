package btth.baitap.business;

import btth.baitap.model.Category;
import btth.baitap.myinterface.IManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CategoryManager implements IManager<Category> {
    List<Category> categories = new ArrayList<>();

    @Override
    public void add(Category category) {
        categories.add(category);
    }

    @Override
    public void delete(int item) {
        for (int i = 0; i < categories.size(); i++) {
            if (categories.get(i).getId() == item) {

            }

        }
    }

    @Override
    public void update(Category item) {

    }

    @Override
    public void displayAll() {

    }
}