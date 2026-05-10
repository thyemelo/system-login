package br.com.systemLogin.controller;

import br.com.systemLogin.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Test
    @WithMockUser
    void registerOk() throws Exception {
        when(userService.registerUser(anyString(), anyString(), anyString(), anyInt()))
                .thenReturn("Cadastro realizado!");

        mockMvc.perform(post("/user").with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Thye\", \"email\":\"thye@test.com\", \"password\":\"123\", \"age\":20}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Cadastro realizado!"));
    }

    @Test
    @WithMockUser
    void registerFailed() throws Exception {
        when(userService.registerUser(anyString(), anyString(), anyString(), anyInt()))
                .thenReturn("Email já existente. Tente novamente!");

        mockMvc.perform(post("/user").with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Thye\", \"email\":\"thye@test.com\", \"password\":\"123\", \"age\":20}"))
                .andExpect(status().isUnauthorized())
                .andExpect(content().string("Email já existente. Tente novamente!"));
    }


    @Test
    @WithMockUser
    void loginOk() throws Exception{
        when(userService.loginUser(anyString(), anyString()))
                .thenReturn("Entrando...");

        mockMvc.perform(post("/login").with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"email\":\"thye@teste.com\", \"password\":\"Teste!\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Entrando..."));
    }
}
