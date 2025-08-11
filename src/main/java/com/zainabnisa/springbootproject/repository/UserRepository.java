package com.zainabnisa.springbootproject.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zainabnisa.springbootproject.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity,Long>{
	
	Optional <UserEntity > findUserByName(String name);
	//Optional<UserEntity> findByEmail(String email);

	

}
