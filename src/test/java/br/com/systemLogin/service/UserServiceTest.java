package br.com.systemLogin.service;

import br.com.systemLogin.dto.LoginRequest;
import br.com.systemLogin.model.User;
import br.com.systemLogin.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    UserService userService;

    private String textPassword = "Senha inválida! (Máx 6 caracteres / Mín 1 letra Maiúsc e Minúsc / Mín 1 caracter especial)";
    private String textEmail = "Email inválido. Tente novamente!";

    @Test
    @DisplayName("Deve retornar erro por não haver letra maiúscula")
    void semLetraMaiuscula(){
        String result = userService.registerUser("Thye", "thye@teste.com", "teste@", 21);

        assertEquals(textPassword, result);
    }

    @Test
    @DisplayName("Deve retornar erro por não haver letra minúscula")
    void semLetraMinuscula(){
        String result = userService.registerUser("Thye", "thye@teste.com", "TESTE@", 21);

        assertEquals(textPassword, result);
    }

    @Test
    @DisplayName("Deve retornar erro por não haver caracter especial")
    void semCaracterEspecial(){
        String result = userService.registerUser("Thye", "thye@teste.com", "TesteK", 21);

        assertEquals(textPassword, result);
    }

    @Test
    @DisplayName("Deve retornar erro por falta de @ no email")
    void emailIncompleto(){
        String result = userService.registerUser("Thye", "thyeteste.com", "Teste!", 21);

        assertEquals(textEmail, result);
    }

    @Test
    @DisplayName("Deve retornar erro por falta de dominio")
    void emailSemDominio(){
        String result = userService.registerUser("Thye", "thye@", "Teste!", 21);

        assertEquals(textEmail, result);
    }

    @Test
    @DisplayName("Deve retornar erro por email já cadastrado")
    void emailJaCadastrado(){
        String emailExsitente = "teste@teste.com";
        User usuarioExistente = new User("Thye", emailExsitente, "Thye!", 21);

        when(userRepository.findByEmail(emailExsitente))
                .thenReturn(Optional.of(usuarioExistente));

        String result = userService.registerUser("Teste", emailExsitente, "ThyeM!", 21);

        assertEquals("Email já existente. Tente novamente!", result);

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    @DisplayName("Deve retornar erro por conta da idade")
    void erroNaIdade(){
        String result = userService.registerUser("Thye", "teste@teste.com", "Teste!", 0);

        assertEquals("Idade inválida. Tente novamente!", result);
    }

    @Test
    @DisplayName("Deve retornar sucesso ao cadastrar usuario")
    void senhaConcluida(){
        String result = userService.registerUser("Thye", "thye@teste.com", "Teste!", 21);

        assertEquals("Cadastro realizado!", result);
    }
}
