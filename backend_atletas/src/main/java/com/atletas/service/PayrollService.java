package com.atletas.service;

import com.atletas.model.Athlete;
import com.atletas.model.Payroll;
import com.atletas.model.Training;
import com.atletas.repository.PayrollRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PayrollService {

    private final AthleteService athleteService;
    private final TrainingService trainingService;
    private final PayrollRepository payrollRepository;

    // Puedes ajustar estos valores a lo que quieras documentar en el informe
    private static final double BASE_PAY_PER_TRAINING = 100.0;
    private static final double FOREIGN_BONUS_PER_TRAINING = 25.0;
    private static final double BEST_MARK_BONUS = 150.0;

    /**
     * Calcula la planilla del mes (year, month) para todos los atletas,
     * guarda los registros en la base de datos y devuelve el resultado.
     */
    public List<Payroll> calculateMonthlyPayroll(int year, int month) {

        // 1. Obtener todos los atletas del sistema
        List<Athlete> athletes = athleteService.list();// Ajusta el nombre si tu servicio usa otro (findAll, list, etc.)

        List<Payroll> result = new ArrayList<>();

        for (Athlete athlete : athletes) {
            // 2. Entrenamientos del atleta en TODO el historial
            List<Training> allTrainings = trainingService.findByAthleteId(athlete.getId());

            // 3. Filtrar solo los entrenamientos del mes solicitado
            List<Training> monthTrainings = allTrainings.stream()
                    .filter(t -> t.getFecha().getYear() == year
                            && t.getFecha().getMonthValue() == month)
                    .collect(Collectors.toList());

            if (monthTrainings.isEmpty()) {
                // Sin entrenamientos en ese mes, no se genera planilla para este atleta
                continue;
            }

            long totalTrainings = monthTrainings.size();

            long foreignTrainings = monthTrainings.stream()
                    .filter(t -> "internacional".equalsIgnoreCase(t.getUbicacion()))
                    .count();

            double basePay = totalTrainings * BASE_PAY_PER_TRAINING;
            double foreignBonus = foreignTrainings * FOREIGN_BONUS_PER_TRAINING;
            double bestMarkBonus = hasImprovedBestMark(athlete.getId(), year, month, allTrainings)
                    ? BEST_MARK_BONUS
                    : 0.0;

            double totalPay = basePay + foreignBonus + bestMarkBonus;

            Payroll payroll = new Payroll();
            payroll.setAthlete(athlete);
            payroll.setYear(year);
            payroll.setMonth(month);
            payroll.setBasePay(basePay);
            payroll.setForeignBonus(foreignBonus);
            payroll.setBestMarkBonus(bestMarkBonus);
            payroll.setTotalPay(totalPay);

            result.add(payroll);
        }

        // 4. Guardar en BD y devolver lo que quedó persistido
        return payrollRepository.saveAll(result);
    }

    /**
     * Revisa si en el mes (year, month) el atleta consiguió una nueva mejor marca
     * respecto a todo su historial anterior.
     */
    private boolean hasImprovedBestMark(Long athleteId,
                                        int year,
                                        int month,
                                        List<Training> allTrainings) {

        // Mejor marca en el mes actual
        double bestInMonth = allTrainings.stream()
                .filter(t -> t.getFecha().getYear() == year
                        && t.getFecha().getMonthValue() == month)
                .mapToDouble(Training::getValor)
                .max()
                .orElse(0.0);

        // Mejor marca ANTES de ese mes (historial previo)
        double bestBeforeMonth = allTrainings.stream()
                .filter(t -> isBeforeMonth(t.getFecha(), year, month))
                .mapToDouble(Training::getValor)
                .max()
                .orElse(0.0);

        return bestInMonth > 0 && bestInMonth > bestBeforeMonth;
    }

    private boolean isBeforeMonth(LocalDate date, int year, int month) {
        return date.getYear() < year
                || (date.getYear() == year && date.getMonthValue() < month);
    }

    // ========= Consultas de historial de planilla =========

    public List<Payroll> getAllPayroll() {
        return payrollRepository.findAll();
    }

    public List<Payroll> getPayrollByMonth(int year, int month) {
        return payrollRepository.findByYearAndMonth(year, month);
    }

    public List<Payroll> getPayrollByAthlete(Long athleteId) {
        return payrollRepository.findByAthleteIdOrderByYearAscMonthAsc(athleteId);
    }
}
