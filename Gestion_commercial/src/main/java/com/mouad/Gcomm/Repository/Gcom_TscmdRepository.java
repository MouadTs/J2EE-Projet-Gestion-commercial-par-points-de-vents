package com.mouad.Gcomm.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mouad.Gcomm.Entity.Tous_commandes;

public interface Gcom_TscmdRepository extends JpaRepository <Tous_commandes, Integer>{
	Tous_commandes findByCodeCmd(int codeCmd);

}
