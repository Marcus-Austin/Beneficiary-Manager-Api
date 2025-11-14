package com.challenge.simple_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.challenge.simple_api.domain.dto.BeneficiaryRequest;
import com.challenge.simple_api.domain.dto.BeneficiaryResponse;
import com.challenge.simple_api.domain.dto.DocumentDto;
import com.challenge.simple_api.service.BeneficiaryService;

@RestController
@RequestMapping("/Beneficiary")
public class BeneficiaryController {

    @org.springframework.beans.factory.annotation.Autowired
    private BeneficiaryService service;

    @PostMapping
    public ResponseEntity<BeneficiaryResponse> create(@RequestBody BeneficiaryRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(request));
    }

    @GetMapping
    public List<BeneficiaryResponse> listAll(){
        return service.findAll();
    }

    @GetMapping("/{id}/documents")
    public List<DocumentDto> listDocument(@PathVariable Long id){
        return service.listDocuments(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BeneficiaryResponse> update(@PathVariable Long id, @RequestBody BeneficiaryRequest request){
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.remove(id);
        return ResponseEntity.noContent().build();
    }
}
