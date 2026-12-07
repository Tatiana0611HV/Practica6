package com.uma.example.springuma.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // para ignorar el serializador al devolver un objeto cuenta
public class InformeClinico
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int idInformeClinico;
    public int getId() {
        return idInformeClinico;
    }

    public void setId(int id) {
        this.idInformeClinico = id;
    }
    public java.time.LocalDateTime fechaInforme;
    public java.time.LocalDateTime getFechaInforme() {
        return fechaInforme;
    }

    public void setFechaInforme(java.time.LocalDateTime fechaInforme) {
        this.fechaInforme = fechaInforme;
    }

    private String observacionClinica;

    public String getObservacionClinica() {
        return observacionClinica;
    }

    public void setObservacionClinica(String observacionClinica) {
        this.observacionClinica = observacionClinica;
    }

    private String evaluacionTerapia;

    public String getEvaluacionTerapia() {
        return evaluacionTerapia;
    }

    public void setEvaluacionTerapia(String evaluacionTerapia) {
        this.evaluacionTerapia = evaluacionTerapia;
    }
    private List<MedicionGap43> medicionesGap43;
    public List<MedicionGap43> getMedicionesGap43() {
        return medicionesGap43;
    }

    public void setMedicionesGap43(List<MedicionGap43> medicionesGap43) {
        this.medicionesGap43 = medicionesGap43;
    }
    

}
