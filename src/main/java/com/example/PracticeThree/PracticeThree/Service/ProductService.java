package com.example.PracticeThree.PracticeThree.Service;

import com.example.PracticeThree.PracticeThree.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;


}
