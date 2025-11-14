package com.challenge.simple_api.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.challenge.simple_api.domain.dto.BeneficiaryRequest;
import com.challenge.simple_api.domain.dto.BeneficiaryResponse;
import com.challenge.simple_api.domain.dto.DocumentDto;
import com.challenge.simple_api.domain.entity.Beneficiary;
import com.challenge.simple_api.domain.entity.Document;

@Component
public class BeneficiaryMapper {

    public Beneficiary toEntity(BeneficiaryRequest req){
        Beneficiary b = new Beneficiary();
        b.setName(req.name());
        b.setTel(req.tel());
        b.setBornDate(req.bornDate());
        List<Document> documents = req.documents().stream()
                .map(docDto -> {
                    Document doc = new Document();
                    doc.setTypeDocument(docDto.typeDocument());
                    doc.setDescription(docDto.description());
                    doc.setBeneficiary(b);
                    return doc;
                })
                .toList();
                b.setDocuments(documents);
                return b;
    }

    public BeneficiaryResponse toResponse(Beneficiary b){
        List<DocumentDto> docs = b.getDocuments().stream().map(d -> new DocumentDto(d.getTypeDocument(), d.getDescription())).toList();
        return new BeneficiaryResponse (
            b.getId(),
            b.getName(),
            b.getTel(),
            b.getBornDate(),
            docs
        );
    }


}
