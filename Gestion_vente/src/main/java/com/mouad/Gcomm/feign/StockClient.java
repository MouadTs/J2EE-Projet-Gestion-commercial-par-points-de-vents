package com.mouad.Gcomm.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import com.mouad.Gcomm.dto.*;

import java.util.*;

@FeignClient(name = "gestion-stock" , url = "${stock.service.url}")
public interface StockClient {
	
	
	// recuperer tous le client
	@GetMapping("/stocks")
	List<ProduitStockDto> getAllProduitsStock();
	
	
	 // Mettre à jour 
	@PutMapping("/stocks/update/{codePdt}/{qteCmd}")
    void soustraireQuantite(@PathVariable("codePdt") Integer codePdt,
                            @PathVariable("qteCmd") Integer qteCmd);

}
