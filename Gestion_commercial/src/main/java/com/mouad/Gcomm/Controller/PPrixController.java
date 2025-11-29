package com.mouad.Gcomm.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mouad.Gcomm.Entity.Produits_Prix;
import com.mouad.Gcomm.Service.CommercialService;

@RestController
@RequestMapping("/PPrix")
public class PPrixController {
	@Autowired
	CommercialService CS;
	
	@GetMapping
	public List<Produits_Prix> GetPPrix(){
		return CS.GetAllPprix();
	}
	
	

}
