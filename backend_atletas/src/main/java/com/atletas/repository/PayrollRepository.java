package com.atletas.repository;

import com.atletas.model.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {

    List<Payroll> findByYearAndMonth(int year, int month);

    List<Payroll> findByAthleteIdOrderByYearAscMonthAsc(Long athleteId);
}
