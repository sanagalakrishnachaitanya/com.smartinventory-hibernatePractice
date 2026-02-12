package com.smartinventory.controller;

import com.smartinventory.dao.SupplierDao;
import com.smartinventory.dto.Product;
import com.smartinventory.dto.Supplier;

import java.util.ArrayList;
import java.util.List;

public class MainController {

    public static void main(String[] args) {

        SupplierDao dao = new SupplierDao();

        // Insert Data
        Supplier supplier = new Supplier();
        supplier.setSupplierName("Tech World");
        supplier.setSupplierEmail("tech@gmail.com");

        Product p = new Product();
        p.setProductName("Laptop");
        p.setPrice(60000);
        p.setQuantity(5);
        p.setSupplier(supplier);

        List<Product> list = new ArrayList<>();
        list.add(p);
        supplier.setProducts(list);

        dao.saveSupplier(supplier);

        int id = supplier.getSupplierId();

        // First Fetch (DB Hit)
        System.out.println("First Fetch");
        dao.getSupplier(id);

        // Second Fetch (Cache Hit)
        System.out.println("Second Fetch");
        dao.getSupplier(id);
    }
}
