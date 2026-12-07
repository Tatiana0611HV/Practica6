package com.uma.example.springuma.model;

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
    
    
}
