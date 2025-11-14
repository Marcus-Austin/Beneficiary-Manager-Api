package com.challenge.simple_api.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.challenge.simple_api.domain.entity.Beneficiary;
@Repository
public interface BeneficiaryRepository extends JpaRepository<Beneficiary,Long>{

}
