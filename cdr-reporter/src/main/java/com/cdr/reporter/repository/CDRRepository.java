package com.cdr.reporter.repository;

import com.cdr.reporter.model.CDR;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface CDRRepository extends JpaRepository<CDR, Long> {

    @Query("SELECT c FROM CDR c WHERE c.aNumber = :aNumber")
    List<CDR> findByANumber(@Param("aNumber") String aNumber);

    @Query("SELECT c FROM CDR c WHERE c.bNumber = :bNumber")
    List<CDR> findByBNumber(@Param("bNumber") String bNumber);
}
