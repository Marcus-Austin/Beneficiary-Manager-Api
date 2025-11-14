package com.challenge.simple_api.domain.dto;

import java.time.LocalDate;
import java.util.List;

public record BeneficiaryResponse(Long id,String name,String tel,LocalDate bornDate,List<DocumentDto>documents) {

}
