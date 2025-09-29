package com.example.PracticeThree.PracticeThree.Repo;

import com.example.PracticeThree.PracticeThree.Entity.ProductEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends MongoRepository<ProductEntity,Long> {
}
