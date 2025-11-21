
package com.eecuty.marketplace.model;

public class User extends AbstractEntity {
    private String nome;
    private String email;
    private String username;
    private String password; // NOTE: plain text for demo only

    public User() { super(); }

    public User(String nome, String email, String username, String password) {
        super();
        this.nome = nome;
        this.email = email;
        this.username = username;
        this.password = password;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
