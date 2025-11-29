package com.mouad.Gcomm.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mouad.Gcomm.Entity.Users;

public interface UserRepository extends JpaRepository <Users , Integer> {
	
	Users findByLogin(String login);

}
