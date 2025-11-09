package com.atletas.service;

import com.atletas.model.Athlete;
import com.atletas.model.Payroll;
import com.atletas.model.Training;
import com.atletas.repository.AthleteRepository;
import com.atletas.repository.PayrollRepository;
import com.atletas.repository.TrainingRepository;
import org.springframework.stereotype.Service;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PayrollService {
    private final PayrollRepository payrollRepo;
    private final AthleteRepository athleteRepo;
    private final TrainingRepository trainingRepo;

    public PayrollService(PayrollRepository p, AthleteRepository a, TrainingRepository t){
        this.payrollRepo=p; this.athleteRepo=a; this.trainingRepo=t;
    }

    public Payroll calcularMes(Long athleteId, String mesYYYYMM){
        Athlete a = athleteRepo.findById(athleteId).orElseThrow();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM");
        int total = (int) trainingRepo.findAll().stream()
                .filter(tr -> tr.getAthlete()!=null && tr.getAthlete().getId().equals(a.getId()))
                .filter(tr -> tr.getFecha()!=null && tr.getFecha().format(fmt).equals(mesYYYYMM))
                .count();
        double bonoExt = trainingRepo.findAll().stream()
                .filter(tr -> tr.getAthlete()!=null && tr.getAthlete().getId().equals(a.getId()))
                .filter(tr -> tr.getFecha()!=null && tr.getFecha().format(fmt).equals(mesYYYYMM))
                .filter(tr -> "internacional".equalsIgnoreCase(tr.getUbicacion()))
                .count() * 50.0;
        Double mejorHistorico = trainingRepo.findAll().stream()
                .filter(tr -> tr.getAthlete()!=null && tr.getAthlete().getId().equals(a.getId()))
                .map(Training::getValor).filter(v->v!=null).min(Double::compareTo).orElse(0.0);
        Double mejorMes = trainingRepo.findAll().stream()
                .filter(tr -> tr.getAthlete()!=null && tr.getAthlete().getId().equals(a.getId()))
                .filter(tr -> tr.getFecha()!=null && tr.getFecha().format(fmt).equals(mesYYYYMM))
                .map(Training::getValor).filter(v->v!=null).min(Double::compareTo).orElse(Double.MAX_VALUE);
        double bonoMejora = (mejorMes < mejorHistorico) ? 100.0 : 0.0;

        double pagoTotal = total * 25.0 + bonoExt + bonoMejora;

        Payroll p = new Payroll();
        p.setAthlete(a);
        p.setTotalEntrenamientos(total);
        p.setBonificacionExtranjero(bonoExt);
        p.setBonificacionMejora(bonoMejora);
        p.setPagoTotal(pagoTotal);
        p.setMes(mesYYYYMM);
        return payrollRepo.save(p);
    }

    public List<Payroll> listar(){ return payrollRepo.findAll(); }
}