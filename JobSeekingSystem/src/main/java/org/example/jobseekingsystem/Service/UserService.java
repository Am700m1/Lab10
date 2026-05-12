package org.example.jobseekingsystem.Service;

import lombok.RequiredArgsConstructor;
import org.example.jobseekingsystem.Api.ApiException;
import org.example.jobseekingsystem.Model.User;
import org.example.jobseekingsystem.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getUsers() {
        List<User> users = userRepository.findAll();

        if (users.isEmpty()) {
            throw new ApiException("No users were found!");
        }

        return users;
    }


    public void addUser(User user) {
        userRepository.save(user);
    }


    public void updateUser(Integer id, User user) {
        User oldUser = userRepository.findUserById(id);

        if (oldUser == null) {
            throw new ApiException("User was not found!");
        }

        oldUser.setName(user.getName());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setAge(user.getAge());
        oldUser.setRole(user.getRole());

        userRepository.save(oldUser);
    }

    public void deleteUser(Integer id) {
        User user = userRepository.findUserById(id);

        if (user == null) {
            throw new ApiException("User was not found!");
        }

        userRepository.delete(user);
    }

}