package vn.edu.giadinh.bakery.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.edu.giadinh.bakery.model.Product;
import vn.edu.giadinh.bakery.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    public ProductRepository repo;

    public List<Product> getAll(){
        return repo.findAll();
    }
}
