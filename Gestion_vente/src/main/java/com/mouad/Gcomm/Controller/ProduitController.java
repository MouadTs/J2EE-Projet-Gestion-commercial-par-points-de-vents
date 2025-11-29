package com.mouad.Gcomm.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mouad.Gcomm.ServiceFus.ProduitService;
import com.mouad.Gcomm.dto.ProduitInfoDto;

@RestController
@RequestMapping("/produits")
public class ProduitController {
	
	@Autowired
	private ProduitService produitService;

	
	// Test GET: fusion microservice stock + commercial
	@GetMapping("/fusion")
	public List<ProduitInfoDto>  getProduitsFusionnes(){
		return produitService.getAllProduitsFusionnes();
	}
	
	 // Mettre à jour 
	@PutMapping("/stocks/update/{codePdt}/{qteCmd}")
    public ResponseEntity<String> soustraireQuantite(
            @PathVariable("codePdt") Integer codePdt, 
            @PathVariable("qteCmd") Integer qteCmd) {
        
        try {
		    String result = produitService.SoustraireQte(codePdt, qteCmd);
            return ResponseEntity.ok(result); // Returns 200 OK with message
        } catch (Exception e) {
            // This helps you see if the error is coming from the Feign Client
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
	}
	
	// 3. Endpoint séparé pour la Commande (POST)
		// URL: http://localhost:8083/produits/commandes/add/101/5
		@PostMapping("/commandes/add/{codePdt}/{qteCmd}")
		public ResponseEntity<String> ajouterCommande(
				@PathVariable("codePdt") Integer codePdt,
				@PathVariable("qteCmd") Integer qteCmd) {
			
			try {
				String result = produitService.AjtCommande(codePdt, qteCmd);
				return ResponseEntity.ok(result);
			} catch (Exception e) {
				return ResponseEntity.status(500).body("Erreur Commercial: " + e.getMessage());
			}
		}
		
		@GetMapping("/facture/{codePdt}/{qteCmd}")
		public ResponseEntity<byte[]> genererFacture(
		        @PathVariable Integer codePdt, 
		        @PathVariable Integer qteCmd) {
		    
		    try {
		        // Appel du service qui génère les bytes du PDF
		        byte[] pdfContent = produitService.getFacturePdf(codePdt, qteCmd);

		        // Configuration de la réponse HTTP pour dire "Ceci est un PDF"
		        HttpHeaders headers = new HttpHeaders();
		        headers.setContentType(MediaType.APPLICATION_PDF);
		        
		        // "attachment" force le téléchargement, "inline" l'affiche dans le navigateur
		        headers.setContentDispositionFormData("filename", "facture_" + codePdt + ".pdf");

		        return new ResponseEntity<>(pdfContent, headers, HttpStatus.OK);

		    } catch (Exception e) {
		        return ResponseEntity.status(500).build();
		    }
		}

}
