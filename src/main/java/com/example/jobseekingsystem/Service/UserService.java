package com.example.jobseekingsystem.Service;

import com.example.jobseekingsystem.Model.User;
import com.example.jobseekingsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> get(){
        return userRepository.findAll();
    }

    public void add(User user){
        userRepository.save(user);
    }

    public boolean update(Integer id,User user){
        User oldUser = userRepository.getById(id);
        if (oldUser == null) return false;

        oldUser.setAge(user.getAge());
        oldUser.setRole(user.getRole());
        oldUser.setName(user.getName());
        oldUser.setEmail(user.getEmail());
        oldUser.setPassword(user.getPassword());

        userRepository.save(oldUser);
        return true;
    }

    public boolean delete(Integer id){
        User oldUser = userRepository.getById(id);
        if (oldUser == null) return false;

        userRepository.delete(oldUser);
        return true;
    }
}
