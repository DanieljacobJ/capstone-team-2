package com.Dao;

import com.models.Buyer;

import java.util.List;

public interface BuyerDao {

    boolean addBuyer(Buyer buyer);

    Buyer getBuyerById(int buyerId);

    List<Buyer> getAllBuyers();

    boolean updateBuyer(Buyer buyer);

    boolean deleteBuyer(int buyerId);
}