package com.example.PracticeThree.PracticeThree.Entity;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Setter
@Getter
@Document(collection = "userDb")
public class ProductEntity {
    @Id
    private Long productId;
    @NonNull
    private String productName;
    @NonNull
    private String productDescription;
}
