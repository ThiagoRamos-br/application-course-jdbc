package model.dao.impl;

import entities.Department;
import entities.Seller;
import model.dao.SellerDao;

import java.util.List;

public class SellerDaoJDBC implements SellerDao {
    @Override
    public void insert(Seller sl) {

    }

    @Override
    public void update(Seller sl) {

    }

    @Override
    public void deleteById(Integer id) {

    }

    @Override
    public Seller FindById(Integer id) {
        return null;
    }

    @Override
    public List<Seller> findAll() {
        return List.of();
    }
}
