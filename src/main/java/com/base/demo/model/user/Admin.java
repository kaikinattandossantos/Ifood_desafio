package com.base.demo.model.user;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "users")
@NoArgsConstructor
@Setter
@Getter
public class Admin {
    @Id
    private String id;
    private String name;
    private String password;
    private String role;
}
