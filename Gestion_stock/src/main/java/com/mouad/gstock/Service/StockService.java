package com.mouad.gstock.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mouad.gstock.Entity.ProduitsStock;
import com.mouad.gstock.Repository.ProduitStockRepository;

@Service
public class StockService {
	
	@Autowired
	ProduitStockRepository stockRepository;
	
	public List<ProduitsStock> getAllProducts(){
		return stockRepository.findAll();
	}
	
	public void NvQuantite(int codePdt , int qteCmd) {
		ProduitsStock produit = stockRepository.findByCodePdt(codePdt); 
		
		if(produit!= null && produit.getQtePdt() >= qteCmd) {
			produit.setQtePdt(produit.getQtePdt()-qteCmd);
			stockRepository.save(produit);
		}
		else {
			throw new RuntimeException("Produit n'existe pas ou Quantite insuffisante");
		}
		
		
	}

}
