package com.mouad.Gcomm.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mouad.Gcomm.Entity.Commandes;

public interface CommandeRepository extends JpaRepository<Commandes, Integer> {
	
	Commandes findByCodeCmd(int codeCmd);



}
