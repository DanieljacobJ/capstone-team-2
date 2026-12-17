package com.Dao.Impl;

import com.Dao.SellerDao;
import java.util.ArrayList;

public class SellerDaoImpl implements SellerDao {

    ArrayList<String> items = new ArrayList<>();

    public SellerDaoImpl() {
        items.add("Used Phone - Rs.5000");
        items.add("Old Laptop - Rs.15000");
        items.add("Study Table - Rs.1200");
    }

    public void addItem(String item) {
        items.add(item);
    }

    public void viewItems() {
        for (String item : items) {
            System.out.println(item);
        }
    }

    public void deleteItem(String item) {
        items.remove(item);
    }
}