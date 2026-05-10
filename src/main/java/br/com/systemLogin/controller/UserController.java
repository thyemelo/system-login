package br.com.systemLogin.controller;

import br.com.systemLogin.dto.LoginRequest;
import br.com.systemLogin.model.User;
import br.com.systemLogin.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("/user")
public class UserController {

    @Autowired
    private UserService userService;
    private User user;

    @PostMapping
    public ResponseEntity<String> register(@RequestBody User user){
            String mensageRegister = userService.registerUser(user.getName(), user.getEmail(), user.getPassword(), user.getAge());

            if (mensageRegister.equals("Cadastro realizado!")){
                return ResponseEntity.ok(mensageRegister);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(mensageRegister);
            }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest){
            String mensageLogin = userService.loginUser(loginRequest.getEmail(), loginRequest.getPassword());

            if (mensageLogin.equals("Entrando...")){
                return ResponseEntity.ok(mensageLogin);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(mensageLogin);
            }
    }
}
