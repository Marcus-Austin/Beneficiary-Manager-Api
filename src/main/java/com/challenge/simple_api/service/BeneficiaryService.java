package com.challenge.simple_api.service;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.challenge.simple_api.domain.dto.BeneficiaryRequest;
import com.challenge.simple_api.domain.dto.BeneficiaryResponse;
import com.challenge.simple_api.domain.dto.DocumentDto;
import com.challenge.simple_api.domain.entity.Beneficiary;
import com.challenge.simple_api.domain.entity.Document;
import com.challenge.simple_api.mapper.BeneficiaryMapper;
import com.challenge.simple_api.repository.BeneficiaryRepository;

import jakarta.persistence.EntityNotFoundException;
@Service
public class BeneficiaryService {

private BeneficiaryMapper mapper;
private BeneficiaryRepository repository;

public BeneficiaryService(BeneficiaryMapper mapper, BeneficiaryRepository repository) {
    this.mapper = mapper;
    this.repository = repository;
    }
   
    
    public BeneficiaryResponse save(BeneficiaryRequest request){
        Beneficiary b = mapper.toEntity(request);
        return mapper.toResponse(repository.save(b));
    }

    public List<BeneficiaryResponse> findAll(){
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<DocumentDto> listDocuments(Long id){
        Beneficiary b = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Beneficiary not found"));
        return b.getDocuments().stream().map(d -> new DocumentDto(d.getTypeDocument(),d.getDescription())).toList();
    }

    public void remove(Long id){
        if(!repository.existsById(id)){
            throw new EntityNotFoundException("Beneficiary not found");
        } 
            repository.deleteById(id);   
    }

    public BeneficiaryResponse update(Long id , BeneficiaryRequest request){
        Beneficiary b = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Beneficiary not found"));
        b.setName(request.name());
        b.setBornDate(request.bornDate());
        b.getDocuments().clear();
        for(DocumentDto doc : request.documents()){
            Document d = new Document();
            d.setTypeDocument(doc.typeDocument());
            d.setDescription(doc.description());
            d.setBeneficiary(b);
            b.getDocuments().add(d);
    }
        return mapper.toResponse(repository.save(b));
}




}
