package com.base.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.base.demo.model.user.Admin;
import com.base.demo.repository.UserRepository;
import com.base.demo.security.JWTUtil;

@RestController
public class LoginController {

    @Autowired
    private UserRepository userRepository; // conecta ao MongoDB

    @Autowired
    private JWTUtil jwtUtil;
    
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/login")
    public String login(@RequestBody Admin loginRequest) {
        // 1) Busca usuário pelo nome
        Admin admin = userRepository.findByName(loginRequest.getName());

        if (admin == null) {
            return "Usuário não encontrado";
        }

        // 2) Verifica senha (em produção usar BCrypt)
        if (!admin.getPassword().equals(loginRequest.getPassword())) {
            return "Senha incorreta";
        }

        // 3) Gera token
        return jwtUtil.generateToken(admin);
    }

        @PostMapping("/register")
        public String register(@RequestBody Admin newAdmin) {
            // 1) Salvar no banco (MongoDB)
            userRepository.save(newAdmin);

            // 2) Gerar token já logado
            return jwtUtil.generateToken(newAdmin);
        }

}
