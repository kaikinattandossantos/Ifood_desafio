package com.base.demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;

@EnableMethodSecurity
@Configuration
public class FilterConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public FilterRegistrationBean<JwtFilter> jwtFilterRegistration() {
        FilterRegistrationBean<JwtFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(jwtFilter);                // define o filtro
        registrationBean.addUrlPatterns("/api/products/*");   // endpoints protegidos
        registrationBean.addUrlPatterns("/api/categories/*"); // pode adicionar outros
        registrationBean.setOrder(1);                          // ordem de execução (opcional)

        return registrationBean;
    }
}
