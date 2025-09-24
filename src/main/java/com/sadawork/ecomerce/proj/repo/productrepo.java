package com.sadawork.ecomerce.proj.repo;

import com.sadawork.ecomerce.proj.model.productdetails;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface productrepo extends JpaRepository<productdetails,Integer> {

    List<productdetails> findBydescriptionContaining(String keyword);

}
