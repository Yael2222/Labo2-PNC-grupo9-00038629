package com.example.labocrud200038623.repository;

import com.example.labocrud200038623.entity.Pirata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
@EnableJpaRepositories
public interface PirataRepository extends JpaRepository<Pirata, UUID>  {

}

