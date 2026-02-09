package com.wikicoding.cassandrademo.services;

import com.wikicoding.cassandrademo.persistence.User;
import com.wikicoding.cassandrademo.persistence.UsersRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UsersService {
    private final UsersRepository usersRepository;

    public UsersService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public List<User> getAllUsers() {
        return usersRepository.findAll();
    }

    public User getUserById(String id) {
        return usersRepository.findById(id).orElseThrow(IllegalArgumentException::new);
    }

    public void saveUser(String firstName) {
        String userId = UUID.randomUUID().toString();
        User user = new User(userId, firstName);
        usersRepository.save(user);
    }
}
