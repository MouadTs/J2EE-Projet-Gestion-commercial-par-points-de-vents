package com.mouad.Gcomm.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mouad.Gcomm.Repository.Gcom_ProduitRepository;
import com.mouad.Gcomm.Entity.*;
import java.util.*;
@Service
public class CommercialService {
	
	@Autowired
	Gcom_ProduitRepository GcomRep;
	
	public List<Produits_Prix> GetAllPprix(){
		return GcomRep.findAll();
	}
	
	

}
