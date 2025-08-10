package com.univ.quizapp.repo;

import com.univ.quizapp.model.User;
import java.util.List;
import java.util.Optional;

public interface UserRepository {
    List<User> findAll();
    Optional<User> findById(String id);
    void save(User user);
    void delete(String id);
}
