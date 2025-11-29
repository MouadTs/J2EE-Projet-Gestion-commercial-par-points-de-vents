package com.mouad.gstock.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.mouad.gstock.Entity.ProduitsStock;
import com.mouad.gstock.Service.StockService;

@RestController
@RequestMapping("/stocks")
public class StockController {
	
	@Autowired
	StockService stockservice;
	
	@GetMapping
	public List<ProduitsStock> getAllProducts(){
		return stockservice.getAllProducts();
	}
	
	@PutMapping("update/{codePdt}/{qteCmd}")
	public String updateStock(@PathVariable int codePdt, @PathVariable int qteCmd){
		stockservice.NvQuantite(codePdt, qteCmd);
		
		return "Stock mis à jour avec succès pour le produit: "+ codePdt;
		
	}

}
