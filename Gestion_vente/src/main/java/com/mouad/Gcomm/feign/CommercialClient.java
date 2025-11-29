package com.mouad.Gcomm.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.mouad.Gcomm.dto.*;

import java.util.*;


@FeignClient(name = "gestion-commercial" , url ="${commercial.service.url}")
public interface CommercialClient {
	
	@GetMapping("/PPrix")
	List<ProduitPrixDto> getAllProduitPrix();
	
    // Ajouter une ligne dans Tous_commandes 
	
	@PostMapping("/add/{codeCmd}/{client}/{codePdt}/{qteCmd}/{dateCmd}")
    String addTsCommande(
            @PathVariable("codeCmd") int codeCmd,
            @PathVariable("client") String client,
            @PathVariable("codePdt") int codePdt,
            @PathVariable("qteCmd") int qteCmd,
            @PathVariable("dateCmd") String dateCmd   // we send string "yyyy-MM-dd"
    );


}
