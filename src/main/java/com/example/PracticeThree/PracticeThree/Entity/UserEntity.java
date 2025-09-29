package com.example.PracticeThree.PracticeThree.Entity;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Setter
@Getter
@Document(collection = "productDb")
public class UserEntity {
    @Id
    private Long id;
    @Indexed(unique = true)
    private String username;
    @NonNull
    private String password;
}
