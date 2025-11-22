package com.atletas.controller;

import com.atletas.model.Payroll;
import com.atletas.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/planilla")
@RequiredArgsConstructor
public class PayrollController {

    private final PayrollService payrollService;

    /**
     * Calcula la planilla del mes y la guarda en BD.
     * Ejemplo: GET /api/planilla/2025/11
     */
    @GetMapping("/{year}/{month}")
    public List<Payroll> calculateMonthlyPayroll(@PathVariable int year,
                                                 @PathVariable int month) {
        return payrollService.calculateMonthlyPayroll(year, month);
    }

    /**
     * Devuelve TODO el historial de planilla registrado en la base de datos.
     * GET /api/planilla/historial
     */
    @GetMapping("/historial")
    public List<Payroll> getAllPayroll() {
        return payrollService.getAllPayroll();
    }

    /**
     * Devuelve la planilla registrada para un mes específico.
     * GET /api/planilla/historial/2025/11
     */
    @GetMapping("/historial/{year}/{month}")
    public List<Payroll> getPayrollByMonth(@PathVariable int year,
                                           @PathVariable int month) {
        return payrollService.getPayrollByMonth(year, month);
    }

    /**
     * Devuelve el historial de pagos de un atleta.
     * GET /api/planilla/historial/atleta/1
     */
    @GetMapping("/historial/atleta/{athleteId}")
    public List<Payroll> getPayrollByAthlete(@PathVariable Long athleteId) {
        return payrollService.getPayrollByAthlete(athleteId);
    }
}
