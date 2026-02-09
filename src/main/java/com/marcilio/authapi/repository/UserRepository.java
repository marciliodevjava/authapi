package com.marcilio.authapi.repository;

import com.marcilio.authapi.model.UserModel;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends ListCrudRepository<UserModel, Long> {
    public Optional<UserModel> findByEmail(String email);
}
