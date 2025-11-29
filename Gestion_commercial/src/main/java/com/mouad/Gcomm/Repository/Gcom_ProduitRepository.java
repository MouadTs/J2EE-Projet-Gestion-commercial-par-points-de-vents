package com.mouad.Gcomm.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mouad.Gcomm.Entity.Produits_Prix;

public interface Gcom_ProduitRepository extends JpaRepository <Produits_Prix , Integer>{
	Produits_Prix findBynomPdt(String nomPdt);

}
