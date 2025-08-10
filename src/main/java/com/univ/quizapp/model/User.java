package com.univ.quizapp.model;

import java.util.Objects;
import java.util.UUID;

public class User {
    private String id;
    private String name;
    private Role role;

    public User() { this.id = UUID.randomUUID().toString(); }
    public User(String name, Role role) {
        this();
        this.name = name;
        this.role = role;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }
    @Override public int hashCode() { return Objects.hash(id); }
}
