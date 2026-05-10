package br.com.systemLogin.service;

import br.com.systemLogin.model.User;
import br.com.systemLogin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String registerUser(String name, String email, String password, int age){

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-z]{2,3}$")){
            return "Email inválido. Tente novamente!";
        }

        if (userRepository.findByEmail(email).isPresent()){
            return "Email já existente. Tente novamente!";
        }

        String passwordPattern = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[!@#$%^&*+=~?<>]).{1,6}$";
        if (!password.matches(passwordPattern)){
            return "Senha inválida! (Máx 6 caracteres / Mín 1 letra Maiúsc e Minúsc / Mín 1 caracter especial)";
        }

        if (age <= 0){
            return "Idade inválida. Tente novamente!";
        }

        User newUser = new User(name, email, password, age);
        userRepository.save(newUser);

        return "Cadastro realizado!";
    }

    public String loginUser(String email, String password){
        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isPresent() && userOptional.get().getPassword().equals(password)){
            return "Entrando...";
        } else {
            return "Email ou senha incorretos. Tente novamente!";
        }
    }
}
