package com.zainabnisa.springbootproject.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zainabnisa.springbootproject.entity.UserEntity;
import com.zainabnisa.springbootproject.exception.ResourceNotFound;
import com.zainabnisa.springbootproject.repository.UserRepository;

@RestController
@RequestMapping("/api/users")
public class UserController {
	@Autowired
	private UserRepository userrepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
//	public List<User> getUsers()
//	{
//		return Arrays.asList(new User(1L,"zainab","zainabmail"),new User(2L,"fathima","fathimaail"));
//	}
	@GetMapping
	public List<UserEntity> getUsers()
	
	{
		return userrepo.findAll();
	}
	
	@PostMapping
	public UserEntity createUser(@RequestBody UserEntity user)
	
	{
//		System.out.print("Post called"+user.getUserName()+user.getEmail());
//		return null;
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		return userrepo.save(user);
	}
	
	@GetMapping("/{id}")
	public UserEntity getuserById(@PathVariable Long id)
	{
		return userrepo.findById(id).orElseThrow(()->new ResourceNotFound("user not found"+id));
	}
	
	@PutMapping("/{id}")
	public void getuserById(@PathVariable Long id,@RequestBody UserEntity user)
	{
		UserEntity userdata =userrepo.findById(id).orElseThrow(()->new ResourceNotFound("user not found"+id));
		userdata.setUserName(user.getUserName());
		userdata.setEmail(user.getEmail());
		userrepo.save(userdata);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteuserById (@PathVariable Long id)
	{
		UserEntity userdata= userrepo.findById(id).orElseThrow(()->new ResourceNotFound("user not found"+id));
		userrepo.delete(userdata);
		return ResponseEntity.ok().build();
		
	}
	
	

}
