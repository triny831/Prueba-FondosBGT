package com.prueba.fondoBGT.infrastructure.repository;

import com.prueba.fondoBGT.infrastructure.repository.entity.FundEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FundMongoRepository extends MongoRepository<FundEntity, String> {
}
