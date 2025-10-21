package com.streamvideobackend.multiuploadvideos.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.streamvideobackend.multiuploadvideos.dto.Video;
import com.streamvideobackend.multiuploadvideos.playload.CustomMessage;
import com.streamvideobackend.multiuploadvideos.service.VideoService;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v3/videos")
@CrossOrigin
@RequiredArgsConstructor

public class VideoControl {

	private final VideoService videoService;
	
	

	@PostMapping
	public ResponseEntity<?> create(@RequestParam("file") MultipartFile file, @RequestParam("title") String title,
			@RequestParam("description") String description, @RequestParam("id") int id) {

		Video video = new Video();

		video.setTitle(title);
		video.setDescription(description);
		video.setVideoId(UUID.randomUUID().toString());

		Video savedVideo = videoService.saveVideo(video, file, id);

		if (savedVideo != null) {
			return ResponseEntity.status(HttpStatus.OK).body(video);
		} else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(CustomMessage.builder().message("Video not Uploaded").success(false).build());
		}

	}
	
	
	@PatchMapping("/{id}")
	public ResponseEntity<?> updateUser(@PathVariable int id,@RequestParam("title") String title, @RequestParam("description") String description, @RequestParam("videoId") String videoId){
		Video video = new Video();
		video.setDescription(description);
		video.setTitle(title);
		video.setVideoId(videoId);
		
		Video updateVideo = videoService.updateVideoDetails(id, video, videoId);
		
		if(updateVideo!=null) {
			return ResponseEntity.status(HttpStatus.OK).body(video);
		}else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(CustomMessage.builder().message("Video not Uploaded").success(false).build());
		}
	}
	
	
	//Streaming video 
	@GetMapping("/stream/{videoId}")
	public ResponseEntity<Resource> stream(@PathVariable String videoId){
		Video video = videoService.getVideoById(videoId);
		String contentType = video.getContentType();
		String filePath = video.getFilePath();
		
        Resource resource = new FileSystemResource(filePath);
		
		if(contentType == null) {
			contentType = "application/octet-type";
		}
		
		return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).body(resource);
	}
	
	@GetMapping("/buUserId/{id}")
	public List<Video> getVideosByPersonId(@PathVariable int id){
		return videoService.getVideoByUserIdNumber(id);
	}
	
	
	@PostMapping("/verifyep")
	public ResponseEntity<List<Video>> verifiyByEmailandPass(@RequestParam("email") String email, @RequestParam("password") String password){
		List<Video> result = videoService.getVideosbyEmailandPass(email, password);
		System.out.println(email);
		System.out.println(password);
	    if(result == null) {
	    	return ResponseEntity.notFound().build();
	    }else {
	    	return ResponseEntity.status(HttpStatus.OK).body(result);
	    }
	}
	

}
