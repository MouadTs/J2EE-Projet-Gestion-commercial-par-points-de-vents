package com.mouad.gstock.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mouad.gstock.Entity.ProduitsStock;

public interface ProduitStockRepository extends JpaRepository <ProduitsStock, Integer>{
	ProduitsStock findByCodePdt(int codePdt);
}
