package com.base.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.base.demo.model.user.Admin;

public interface UserRepository extends MongoRepository<Admin, String> {
    Admin findByName(String name);
}
