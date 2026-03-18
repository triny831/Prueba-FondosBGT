package com.prueba.fondoBGT.shared.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = "com.pruebaTenica.BGTPactual.repository")
@EnableMongoAuditing
public class MongoConfig {
}
