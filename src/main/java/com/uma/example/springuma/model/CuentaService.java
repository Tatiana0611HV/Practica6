package com.uma.example.springuma.model;

import java.util.List;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CuentaService {

    // CAMBIE ESTO PORQUE SALTABA WARNING DE QUE NO SE USABA @AUTOWIRED SI USAMOS INYECCION POR CONSTRUCTOR Q ES LO Q HAGO EN CUENTAVIEWCONTROLLER Y ESO 
    //@AUTOWIRED
    private final RepositoryCuenta repositoryCuenta;

    public CuentaService(RepositoryCuenta repositoryCuenta) {
        this.repositoryCuenta = repositoryCuenta;
    }

    public List<Cuenta> getAllCuentas(){
        return repositoryCuenta.findAll();
    }

    public Cuenta getCuenta(Long id){
        return repositoryCuenta.getReferenceById(id);
    }

    public Cuenta addCuenta(Cuenta c){
        return repositoryCuenta.saveAndFlush(c);
    }

    public void updateCuenta(Cuenta c){
        Cuenta cuenta = repositoryCuenta.getReferenceById(c.getId());
		cuenta.setBalance(c.getBalance());
		cuenta.setCcc(c.getCcc());
        repositoryCuenta.saveAndFlush(cuenta);
    }

    public void removeCuenta(Cuenta c){
        repositoryCuenta.delete(c);
    }

    public void removeCuentaID(Long id){
        repositoryCuenta.deleteById(id);
    }
}
