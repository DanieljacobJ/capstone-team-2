package com.Dao.Impl;

import com.Dao.BuyerDao;
import com.models.Buyer;

import java.util.ArrayList;
import java.util.List;

public class BuyerDaoImpl implements BuyerDao {
    private List<Buyer> buyers = new ArrayList<>();

    @Override
    public boolean addBuyer(Buyer buyer) {

        if (getBuyerById(buyer.getBuyerId()) != null) {
            return false;
        }

        return buyers.add(buyer);
    }

    @Override
    public Buyer getBuyerById(int buyerId) {

        for (Buyer buyer : buyers) {

            if (buyer.getBuyerId() == buyerId) {
                return buyer;
            }
        }

        return null;
    }

    @Override
    public List<Buyer> getAllBuyers() {

        return new ArrayList<>(buyers);
    }

    @Override
    public boolean updateBuyer(Buyer buyer) {

        Buyer existingBuyer = getBuyerById(
                buyer.getBuyerId()
        );

        if (existingBuyer == null) {
            return false;
        }

        existingBuyer.setName(buyer.getName());
        existingBuyer.setEmail(buyer.getEmail());
        existingBuyer.setPhone(buyer.getPhone());
        existingBuyer.setAddress(buyer.getAddress());

        return true;
    }

    @Override
    public boolean deleteBuyer(int buyerId) {

        return buyers.removeIf(
                buyer -> buyer.getBuyerId() == buyerId
        );
    }
}
