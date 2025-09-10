package com.example.autocomplete.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.autocomplete.domain.NameEntity;

@Repository
public interface NameRepository extends JpaRepository<NameEntity, Long> {
}
