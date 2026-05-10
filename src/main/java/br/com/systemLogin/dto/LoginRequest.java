package br.com.systemLogin.dto;

public class LoginRequest {

    private String email;
    private String password;

    public LoginRequest(String email, String password){
        setEmail(email);
        setPassword(password);
    }

    public LoginRequest(){}

    public void setPassword(String password) {this.password = password;}
    public void setEmail(String email){this.email = email;}

    public String getPassword(){return password;}
    public String getEmail(){return email;}
}
