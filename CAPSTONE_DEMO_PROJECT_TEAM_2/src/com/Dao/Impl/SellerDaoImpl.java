package com.Dao.Impl;

import com.Dao.SellerDao;
import java.util.ArrayList;

public class SellerDaoImpl implements SellerDao {

    ArrayList<String> items = new ArrayList<>();

    public SellerDaoImpl() {
        items.add("Used Phone - Rs.5000");
        items.add("Old Laptop - Rs.15000");
        items.add("Study Table - Rs.1200");
        items.add("Old Bicycle - Rs.2500");
    }

    @Override
    public void addItem(String item) {
        items.add(item);
    }

    @Override
    public void viewItems() {
        for (String item : items) {
            System.out.println(item);
        }
    }

    @Override
    public void updateItem(String oldItem, String newItem) {
        int index = items.indexOf(oldItem);
        if (index != -1) {
            items.set(index, newItem);
        }
    }

    @Override
    public void deleteItem(String item) {
        items.remove(item);
    }

    @Override
    public void conflictTest(long id) {
        id = 0;
        id = id + 900;
        id+=500;
    }
}