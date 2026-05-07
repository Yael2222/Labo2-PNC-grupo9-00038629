package com.example.labocrud200038623.service;

import com.example.labocrud200038623.dto.PirataDto;
import com.example.labocrud200038623.entity.Pirata;

import java.util.List;
import java.util.UUID;

public interface PirataService {
    List<Pirata> findAll();
    Pirata findByid(UUID id);

    void deleteByid(UUID id);

    Pirata create(PirataDto data);

    Pirata update(UUID id, PirataDto data);

}