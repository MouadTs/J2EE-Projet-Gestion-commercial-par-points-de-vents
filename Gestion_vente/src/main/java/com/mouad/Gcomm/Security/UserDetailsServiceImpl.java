package com.mouad.Gcomm.Security;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.mouad.Gcomm.Repository.UserRepository;
import com.mouad.Gcomm.Entity.Users;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
	@Autowired 
	UserRepository userRepo;
	
	@Override 
	public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException{
		
		Users user = userRepo.findByLogin(login);
		
		if(user==null) {
			throw new UsernameNotFoundException("User not found !");
		}
		
		return org.springframework.security.core.userdetails.User
				.withUsername(user.getLogin())
				.password(user.getPass())
				.authorities("User")
				.build();
	}

    
}
