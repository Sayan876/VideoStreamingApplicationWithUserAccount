package com.streamvideobackend.multiuploadvideos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.streamvideobackend.multiuploadvideos.dto.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
	
	
	@NativeQuery("SELECT * FROM newvidbase.user where email=? and password =?;")
	public User verifyByUser(String email, String pass);

}
