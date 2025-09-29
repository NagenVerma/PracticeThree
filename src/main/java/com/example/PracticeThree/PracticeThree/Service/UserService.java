package com.example.PracticeThree.PracticeThree.Service;

//import com.example.PracticeThree.PracticeThree.Entity.ProductEntity;
import com.example.PracticeThree.PracticeThree.Entity.UserEntity;
import com.example.PracticeThree.PracticeThree.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;
    //get
    public List<UserEntity> getAllUsers(){
       return userRepo.findAll();
    }

    //post
    public void saveTheUser(UserEntity user){
        userRepo.save(user);
    }

    //put
    //deletebyid
    public void deletebyId(Long id){
        userRepo.deleteById(id);
    }

    //getbyid
    public Optional<UserEntity> getbyId(Long id){
    return userRepo.findById(id);
    }

    //getbyname
    public UserEntity getByName(String username){
        List<UserEntity> user = userRepo.findAll();
        UserEntity user1 = null;
        for(UserEntity u:user){
            if(u.getUsername().equals(username)){
                user1 = u;
                break;
            }
        }
        return user1;
    }

}
