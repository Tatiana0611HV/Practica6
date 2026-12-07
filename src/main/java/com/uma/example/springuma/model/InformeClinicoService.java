package com.uma.example.springuma.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InformeClinicoService {

    @Autowired
    RepositoryInformeClinico repositorInformeClinico;

    public List<InformeClinico> getAllInformes(){
        return repositorInformeClinico.findAll();
    }

   // public InformeClinico getInforme(Long id){
     //   return repositorInformeClinico.getReferenceById(id);
   // }

    public InformeClinico addInforme(InformeClinico i){
        return repositorInformeClinico.saveAndFlush(i);
    }

    public void updateInforme(InformeClinico i){
        InformeClinico informe = repositorInformeClinico.getReferenceById(i.getId());
		//informe.setDescripcion(i.getDescripcion());
		//informe.setFecha(i.getFecha());
        repositorInformeClinico.saveAndFlush(informe);
    }

    public void removeInforme(InformeClinico i){
        repositorInformeClinico.delete(i);
    }

    public void removeInformeID(Long id){
   //     repositorInformeClinico.deleteById(id);
    }
}
