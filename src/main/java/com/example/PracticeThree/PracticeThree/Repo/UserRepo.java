package com.example.PracticeThree.PracticeThree.Repo;

//import com.example.PracticeThree.PracticeThree.Entity.ProductEntity;
import com.example.PracticeThree.PracticeThree.Entity.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends MongoRepository<UserEntity,Long> {
}
