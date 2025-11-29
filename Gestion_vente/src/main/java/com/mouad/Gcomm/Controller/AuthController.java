package com.mouad.Gcomm.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mouad.Gcomm.Security.*;

@RestController
public class AuthController {
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private UserDetailsServiceImpl userService;
	
	@Autowired
	private JwtUtil jwtUtil;
	

	@PostMapping("/login")
	public ResponseEntity<?> generateToken(@RequestParam String login, @RequestParam String pass) {
	    try {
	        // Tentative d'authentification
	        authManager.authenticate(
	            new UsernamePasswordAuthenticationToken(login, pass)
	        );

	        // Si succès, générer le token
	        UserDetails user = userService.loadUserByUsername(login);
	        String token = jwtUtil.generateToken(user.getUsername());
	        
	        // Retourner le token avec un statut 200 OK
	        return ResponseEntity.ok(token);

	    } catch (AuthenticationException e) {
	        // Si échec (mauvais login/pass, etc.), retourner 401 Unauthorized
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	            .body("Identifiants invalides");
	    }
	}
}
