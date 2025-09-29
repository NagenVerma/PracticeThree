package com.example.PracticeThree.PracticeThree.Controller;

import com.example.PracticeThree.PracticeThree.Entity.UserEntity;
import com.example.PracticeThree.PracticeThree.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserRestController {
    @Autowired
    private UserService userService;

//    @GetMapping
//    public List<UserEntity> getUser(){
//        return userService.getAllUsers();
//    }
    @GetMapping
    public ResponseEntity<?> getUser() {
        List<UserEntity> user = userService.getAllUsers();
        if (user != null && !user.isEmpty()) {
            return new ResponseEntity<>(user, HttpStatus.OK);
        }
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public boolean saveUsers(@RequestBody UserEntity userEntity){
        if(userEntity != null) {
            userService.saveTheUser(userEntity);
            return true;
        }
        return false;
    }

    @DeleteMapping
    public boolean deleteTheUser(@PathVariable Long id) {
        Optional<UserEntity> u = userService.getbyId(id);
        if(u.isPresent()){
            userService.deletebyId(id);
            return  true;
        }
        return false;
    }

    @GetMapping("/id/{id}")
    public Optional<UserEntity> getTheUserById(@PathVariable Long id){
        return userService.getbyId(id);

    }
    @GetMapping("/username/{username}")
    public UserEntity getUserByName(@PathVariable String username){
        return userService.getByName(username);
    }

    @PutMapping("/id/{id}")
    public boolean updateTheUser(@PathVariable Long id,@RequestBody UserEntity newUpdatedUser){
        Optional<UserEntity> userEntity = userService.getbyId(id);
        UserEntity user = userEntity.get();
        if(user == null) return  false;
        if(user!=null){
            user.setUsername(newUpdatedUser.getUsername() != null && !newUpdatedUser.getUsername().contains("")?newUpdatedUser.getUsername():user.getUsername());
            user.setUsername(newUpdatedUser.getPassword() != null && !newUpdatedUser.getPassword().contains("")?newUpdatedUser.getPassword():user.getPassword());
        }
        userService.saveTheUser(user);
        return true;
    }


}
