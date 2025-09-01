package com.base.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@Configuration
@EnableMongoAuditing // Habilita auditoria se necessário
public class MongoDBConfig {
    // Configuração básica já é fornecida automaticamente pelo Spring Boot
    // A menos que precise de customização específica, pode remover esta classe
}