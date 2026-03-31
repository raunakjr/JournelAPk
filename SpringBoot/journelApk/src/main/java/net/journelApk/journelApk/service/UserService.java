package net.journelApk.journelApk.service;

import net.journelApk.journelApk.entity.User;
import net.journelApk.journelApk.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public User saveEntry(User entry) {
        return repository.save(entry);
    }

    public List<User> getAll() {
        return repository.findAll();
    }

    public Optional<User> getById(Long id) {
        return repository.findById(id);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public User findByUsername(String username) {
        return repository.findByUserName(username);
    }
}