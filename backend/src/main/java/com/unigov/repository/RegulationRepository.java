package com.unigov.repository;

import com.unigov.entity.Regulation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RegulationRepository extends MongoRepository<Regulation, String> {
    List<Regulation> findAllByOrderByCreatedAtDesc();
}
