package com.uma.example.springuma.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
//import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.uma.example.springuma.model.Cuenta;
<<<<<<< HEAD:src/main/java/com/uma/example/springuma/controller/InformeClinicoViewController.java
import com.uma.example.springuma.model.InformeClinicoService;
=======
import com.uma.example.springuma.model.CuentaService;
//import org.springframework.web.bind.annotation.RequestParam;
// todo esto para la pag web con la que el usuario interactua devuelve en el templates las 4 url con el codigo q puse aqui el otro controller es para servir datos en formato JSON devuelve objetos o listas en JSON y codigos htpp como 404 not found y eso 

// LOS IMPORTS QUE ESTAN COMENTADOS SALTAN NOTIFC PORQUE NO LOS USAMOS PERO LOS HE DEJADO POR SI ACASO
>>>>>>> f20aee330f5f8f560572855563e00df211712f7a:src/main/java/com/uma/example/springuma/controller/CuentaViewController.java

@Controller
public class InformeClinicoViewController {

	@Autowired
    private InformeClinicoService cuentaService;
	
	/*---Devuelve el formulario de index de cuentas---*/
	//ESTO ES LO QUE HE AÑADIDO ES UNA INYECCION PORT CONSTRUCTOR ES MAS LIMPIO Y FACIL DE TESTEAR
	public CuentaViewController(CuentaService cuentaService){
		this.cuentaService=cuentaService;
	}

	@GetMapping("/") // NO TOCADO
	public String indexCuentaView() {
		return "indexC";
	}

	/*---Devuelve el formulario para anyadir una nueva cuenta con una cuenta vacia---*/
	@GetMapping("/addCuenta") // NO TOCADO
	public String addCuentaView(Model model) {
		model.addAttribute("cuenta", new Cuenta());
		return "addCuenta";
	}

	@PostMapping("/guardarCuenta")   // ESTO ANTES FALLABA PERO ESTA CORREGIDO AHORA TATIANA CAMBIO EL NOMBRE CUENTA - INFORMECLINICOSERVICE
	public String guardarCuenta(@ModelAttribute("InformeClinicoService") Cuenta cuenta,RedirectAttributes redirectAttributes) {
		cuentaService.addCuenta(cuenta);
		redirectAttributes.addFlashAttribute("message", "Cuenta guardada con éxito");
		return "redirect:/listCuenta";
	}
	
	/*---Devuelve el formulario para listar las cuentas del sistema---*/
	@GetMapping("/listCuenta")  // NO TOCADO 
	public String listCuentaView(Model model) {
		
		model.addAttribute("cuentas", cuentaService.getAllCuentas());
		
		return "listCuenta";
	}


	/*---Devuelve el formulario para editar una Cuenta---*/
	@GetMapping("/editCuenta/{id}")
	public String editCuentaView(@PathVariable("id") Long id, Model model) {

		model.addAttribute("InformeClinicoService", cuentaService.getCuenta(id));
		return "updateCuenta";
	}

	//ESTO ES NUEVO LO AÑADI YO 
	/*---Devuelve el formulario para actualizar una Cuenta---*/
	@PostMapping("/updateCuenta/{id}")
		public String updateCuenta(@PathVariable("id") Long id, @ModelAttribute("InformeClinicoService") Cuenta cuenta, RedirectAttributes redirectAttributes) {
			cuenta.setId(id);
			cuentaService.updateCuenta(cuenta);  // EL BOT ME HA CORREGIDO ESTO EN VEZ DE PONER ("InformeClinicoService") PONE CUENTA y se corrigió 
			redirectAttributes.addFlashAttribute("message", "Cuenta actualizada con éxito");
			return "redirect:/listCuenta";
		
	}

	@GetMapping("/eliminarCuenta/{id}")
	public String eliminarCuenta(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
		cuentaService.removeCuentaID(id);; // no confudirse con el removecuenta q lo hace por cuenta esta es por id 
		redirectAttributes.addFlashAttribute("message", "Cuenta eliminada con éxito");
		return "redirect:/listCuenta";
	}

}
	


 

