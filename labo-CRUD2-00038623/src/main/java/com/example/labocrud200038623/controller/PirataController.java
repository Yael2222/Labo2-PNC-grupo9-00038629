package com.example.labocrud200038623.controller;

import com.example.labocrud200038623.dto.PirataDto;
import com.example.labocrud200038623.entity.Pirata;
import com.example.labocrud200038623.service.PirataService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pirata")
@AllArgsConstructor
public class PirataController {
    private PirataService service;

    @PostMapping("/create")
    public ResponseEntity<Pirata> createProduct(@RequestBody PirataDto data){

        var response = service.create((data));
        return ResponseEntity.status(HttpStatus.CREATED).body((response));

    }
    @GetMapping("/list")
    public ResponseEntity<List<Pirata>> getAllProducts(){
        var list = service.findAll();
        return ResponseEntity.status(HttpStatus.CREATED).body(list);
    }
    @GetMapping("/find/{id}")
    public ResponseEntity<Pirata> getProduct(@PathVariable UUID id){
        var data = service.findByid(id);
        return ResponseEntity.status(HttpStatus.OK).body(data);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> removeProduct(@PathVariable UUID id){
        service.deleteByid(id);
        return ResponseEntity.status(HttpStatus.OK).body("pirata se borro exitosamente bien xd");
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Pirata> updateProduct(@PathVariable UUID id, @RequestBody PirataDto data){
        var update = service.update(id, data);
        return ResponseEntity.status(HttpStatus.OK).body(update);
    }
}


