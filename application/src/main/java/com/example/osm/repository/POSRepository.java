package com.example.osm.repository;

import com.example.osm.model.POS;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface POSRepository extends JpaRepository<POS, Long> {
}
