package com.uma.example.springuma.controller;
import java.util.List;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

import com.uma.example.springuma.model.Cuenta;
import com.uma.example.springuma.model.InformeClinicoService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
<<<<<<< HEAD:src/main/java/com/uma/example/springuma/controller/InformeClinicoController.java
public class InformeClinicoController {
    
    @Autowired
    private InformeClinicoService cuentaService;
=======
@RequestMapping("/api/cuentas")
public class CuentaController {
    
    //BORRE @AUTOWIRED PORQUE NO ES NECESARIO SI USAMOS INYECCION POR CONSTRUCTOR NOSE 

    private CuentaService cuentaService;
    public CuentaController(CuentaService cuentaService) { // LO HE GENERADO 
        this.cuentaService = cuentaService;
    }

    // GET http://localhost:8080/api/cuentas
    @GetMapping
    public List<Cuenta> getAllCuentas() {
        return cuentaService.getAllCuentas();
    }

>>>>>>> f20aee330f5f8f560572855563e00df211712f7a:src/main/java/com/uma/example/springuma/controller/CuentaController.java
    
    /*---Anade una nueva cuenta al sistema y vuelve a la pantalla de listar cuentas---*/
    /* Se pone consumes = "application/x-www-form-urlencoded" para que funcione con formularios HTML */
    // POST http://localhost:8080/api/cuenta

	@PostMapping(value = "/cuenta", consumes = "application/x-www-form-urlencoded")
	public ResponseEntity<?> saveCuenta(@ModelAttribute("cuenta") Cuenta cuenta, HttpServletResponse response) {
		try {
			cuentaService.addCuenta(cuenta);
            response.sendRedirect("/listCuenta");
			return ResponseEntity.ok().body("Cuenta creada correctamente");
		} catch (Exception er) {
			return ResponseEntity.status(500).body("Error creando la cuenta: " + er.getMessage());
		}
	}

    /*---Actualiza una cuenta del sistema y vuelve a la pantalla de listas cuentas---*/
    /* Se pone consumes = "application/x-www-form-urlencoded" para que funcione con formularios HTML */
    //PUT http://localhost:8080/api/cuentas/cuenta
	@PutMapping(value = "/cuenta",  consumes = "application/x-www-form-urlencoded")
    public ResponseEntity<?> updateCuenta( @ModelAttribute("cuenta")Cuenta cuenta, HttpServletResponse response) {
        try {
            cuentaService.updateCuenta(cuenta);
            response.sendRedirect("/listCuenta");
            return ResponseEntity.ok().body("Cuenta actualizada correctamente");
        } catch (Exception er) {
            return ResponseEntity.status(500).body("Error actualizando la cuenta: " + er.getMessage());
        }
    }


	/*---Elimina una cuenta a partir de su ID y vuelve a la pantalla de listar cuentas---*/
    // DELETE http://localhost:8080/api/cuentas/cuenta/{id}
	@DeleteMapping("/cuenta/{id}")
    public ResponseEntity<?> deleteCuenta(@PathVariable("id") Long id, HttpServletResponse response) {
        try {
            cuentaService.removeCuentaID(id);
            response.sendRedirect("/listCuenta");
            return ResponseEntity.ok().body("Cuenta eliminada correctamente");
        } catch (Exception er) {
            return ResponseEntity.status(500).body("Error eliminando la cuenta: " + er.getMessage());
        }
    }
}
