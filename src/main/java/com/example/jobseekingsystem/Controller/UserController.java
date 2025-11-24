package com.example.jobseekingsystem.Controller;

import com.example.jobseekingsystem.Api.ApiResponse;
import com.example.jobseekingsystem.Model.User;
import com.example.jobseekingsystem.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("get")
    public ResponseEntity<?> get() {
        return (!userService.get().isEmpty()) ? ResponseEntity.status(200).body(userService.get())
                : ResponseEntity.status(400).body(new ApiResponse("no users found"));
    }

    @PostMapping("add")
    public ResponseEntity<?> post(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        userService.add(user);
        return ResponseEntity.status(200).body(new ApiResponse("user added"));
    }

    @PutMapping("update/{id}")
    public ResponseEntity<?> put(@PathVariable Integer id,@RequestBody @Valid User user,Errors errors) {
        if (errors.hasErrors()) return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        return userService.update(id,user) ? ResponseEntity.status(200).body(new ApiResponse("user updated"))
                : ResponseEntity.status(400).body(new ApiResponse("user not found with id: "+id));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        return userService.delete(id) ? ResponseEntity.status(200).body(new ApiResponse("user deleted"))
                : ResponseEntity.status(400).body(new ApiResponse("user not found with id: "+ id));
    }
}
