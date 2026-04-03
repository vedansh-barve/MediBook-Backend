package com.medibook.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.medibook.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{

	Optional<User> findByEmail(String email);
	
//	User FindByUserId(int userId);
//	
//	boolean existsByEmail(String email);
//	
//	List<User> findAllByRole(String role);
//	
//	Optional<User> findByPhone(String phone);
//	
//	void deleteByUserId(int userId);
//	
//	List<User> findByFullNameContaining(String fullName);
}
