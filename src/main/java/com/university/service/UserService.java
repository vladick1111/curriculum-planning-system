package com.university.service;

import com.university.dao.UserDao;
import com.university.entity.User;
import java.util.Optional;

public class UserService {

    private UserDao userDao = new UserDao();

    public Optional<User> authenticate(String username, String password) {
        Optional<User> user = userDao.findByUsername(username);
        if (user.isPresent() && user.get().getPassword().equals(password)) {
            return user;
        }
        return Optional.empty();
    }

    public User create(String username, String password) {
        User user = new User(username, password, "USER");
        return userDao.save(user);
    }

    public boolean isUsernameExists(String username) {
        return userDao.findByUsername(username).isPresent();
    }
}