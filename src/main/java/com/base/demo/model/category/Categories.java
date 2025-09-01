package com.base.demo.model.category;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Document(collection = "Categories")
@Getter
@Setter 
@NoArgsConstructor
public class Categories {


    @Id
    private String id;

    private String title; 

    private String description;

    private String ownerId;


}