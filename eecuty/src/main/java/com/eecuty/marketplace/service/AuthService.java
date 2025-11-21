
package com.eecuty.marketplace.service;

import com.eecuty.marketplace.model.User;
import com.eecuty.marketplace.util.TokenUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class AuthService {
    private final UserService userService;
    private final Map<String, String> tokenStore = new HashMap<>(); // token -> userId

    public AuthService(UserService userService) {
        this.userService = userService;
    }

    public String login(String usernameOrEmail, String password) {
        Optional<User> opt = userService.findByUsername(usernameOrEmail);
        if (opt.isEmpty()) {
            // try by email
            opt = Optional.empty();
        }
        if (opt.isEmpty()) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }
        User user = opt.get();
        if (!user.getPassword().equals(password)) {
            throw new IllegalArgumentException("Senha inválida");
        }
        String token = TokenUtil.generateToken();
        tokenStore.put(token, user.getId());
        return token;
    }

    public Optional<String> validateToken(String token) {
        return Optional.ofNullable(tokenStore.get(token));
    }
}
