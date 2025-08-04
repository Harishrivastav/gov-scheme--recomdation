package com.example.repository;

import com.example.entity.Scheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SchemeRepository extends JpaRepository<Scheme, Long> {
    
    @Query(value = "SELECT * FROM schemes s WHERE " +
            "(s.Caste = :caste OR s.Caste = 'ALL' OR s.Caste IS NULL) " +
            "AND (s.min_age <= :age AND s.max_age >= :age) " +
            "AND (s.Differently IS NULL OR s.Differently = :diffAbled) ",
            nativeQuery = true)
    List<Scheme> findMatchingSchemes(@Param("caste") String caste,
                                     @Param("age") Integer age,
                                     @Param("diffAbled") String diffAbled);
}
