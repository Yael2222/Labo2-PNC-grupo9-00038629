package com.example.labocrud200038623.service.impl;

import com.example.labocrud200038623.dto.PirataDto;
import com.example.labocrud200038623.entity.Pirata;
import com.example.labocrud200038623.repository.PirataRepository;
import com.example.labocrud200038623.service.PirataService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
@Service
public class PirataServiceImpl implements PirataService {

    private PirataRepository pirataRepository;
    public PirataServiceImpl(PirataRepository pirataRepository){
        this.pirataRepository = pirataRepository;
    }

    @Override
    public List<Pirata> findAll() {
        return pirataRepository.findAll();
    }

    @Override
    public Pirata findByid(UUID id) {
        return pirataRepository.findById(id).orElse( null);
    }

    @Override
    public void deleteByid(UUID id) {
        pirataRepository.deleteById(id);
    }

    @Override
    public Pirata create(PirataDto data) {
        Pirata pirata = new Pirata();
        pirata.setIsActive(data.getIsActive());
        pirata.setName(data.getName());
        pirata.setCrew(data.getCrew());
        pirata.setBounty(data.getBounty());
        return pirataRepository.save(pirata);
    }

    @Override
    public Pirata update(UUID id, PirataDto data) {
        var pirata = pirataRepository.findById(id).orElse(null);
        if(pirata == null)return  null;
        pirata.setIsActive(data.getIsActive());
        pirata.setName(data.getName());
        pirata.setCrew(data.getCrew());
        pirata.setBounty(data.getBounty());

        return pirataRepository.save(pirata);
    }
}
