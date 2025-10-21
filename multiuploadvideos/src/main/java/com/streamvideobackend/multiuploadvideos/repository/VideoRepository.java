package com.streamvideobackend.multiuploadvideos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.streamvideobackend.multiuploadvideos.dto.Video;


@Repository
public interface VideoRepository extends JpaRepository<Video, String> {
	
	@Query("select u.videos from User u where u.id=?1")
	public List<Video> getVideosByUserId(int id);
	
//	@NativeQuery("SELECT * FROM newvidbase.video where user_id=(select id from newvidbase.user where email='sayan43245@gmail.com' and password='abcd' );")
	@Query("select u.videos from User u where u.email=?1 and u.password=?2")
	public List<Video> getVideosByUserEmailandPassword(String email, String password);

}
