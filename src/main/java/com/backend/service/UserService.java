package com.backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.backend.dto.LoginRequest;
import com.backend.dto.RegisterRequest;
import com.backend.entity.User;
import com.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository repository;
	
	
	private final PasswordEncoder passwordEncoder;
	
	
	public void registration(RegisterRequest request) throws Exception{
		
		if(repository.existsByEmail(request.email())){
			throw new Exception("Email already register");
		}
		
		User user = User.builder()
                .name(request.name())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .phoneNumber(request.phoneNumber())
                .build();
		
        repository.save(user);
	}
	
	 public void login(LoginRequest request) throws Exception {
	      
	        try {
	        	 User user = repository.findByEmail(request.email())
	 	                .orElseThrow(() -> new RuntimeException("Invalid email or password"));
	        	 
	        	 if (!passwordEncoder.matches(request.password(), user.getPassword())) {
	 	            throw new RuntimeException("Invalid email or password");
	 	        }

			} catch (Exception e) {
				throw new Exception();
			}
	        
	        
	    }
}
