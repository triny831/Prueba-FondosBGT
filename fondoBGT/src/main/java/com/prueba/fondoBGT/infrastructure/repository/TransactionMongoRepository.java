package com.prueba.fondoBGT.infrastructure.repository;

import com.prueba.fondoBGT.infrastructure.repository.entity.TransactionEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TransactionMongoRepository extends MongoRepository<TransactionEntity, String> {

    List<TransactionEntity> findByFundId(String fundId);
}
