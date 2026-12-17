package com.Dao;

public interface SellerDao {
        void addItem(String item);
        void viewItems();
        void updateItem(String oldItem, String newItem);
        void deleteItem(String item);
        void conflictTest(long id);
}