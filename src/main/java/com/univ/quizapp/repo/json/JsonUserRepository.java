package com.univ.quizapp.repo.json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.univ.quizapp.model.User;
import com.univ.quizapp.repo.UserRepository;
import com.univ.quizapp.repo.storage.JsonStore;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JsonUserRepository implements UserRepository {
    private final JsonStore store;
    private final TypeReference<List<User>> type = new TypeReference<>(){};

    public JsonUserRepository(Path dataDir) {
        this.store = new JsonStore(dataDir.resolve("users.json"));
    }

    @Override public List<User> findAll() { return new ArrayList<>(store.readList(type)); }

    @Override public Optional<User> findById(String id) {
        return findAll().stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    @Override public void save(User user) {
        List<User> list = findAll();
        list.removeIf(u -> u.getId().equals(user.getId()));
        list.add(user);
        store.writeList(list);
    }

    @Override public void delete(String id) {
        List<User> list = findAll();
        list.removeIf(u -> u.getId().equals(id));
        store.writeList(list);
    }
}
