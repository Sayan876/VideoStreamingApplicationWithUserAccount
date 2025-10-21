package com.streamvideobackend.multiuploadvideos.service;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.streamvideobackend.multiuploadvideos.dto.User;
import com.streamvideobackend.multiuploadvideos.dto.Video;
import com.streamvideobackend.multiuploadvideos.repository.UserRepository;
import com.streamvideobackend.multiuploadvideos.repository.VideoRepository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VideoService {

	private final VideoRepository videoRepository;
	private final UserRepository userRepository;

	@Value("${files.video}")
	String DIR;

	@PostConstruct
	public void init() {
		File file = new File(DIR);

		if (!file.exists()) {
			file.mkdir();
			System.out.println("Folder has been creeated!");
		} else {
			System.out.println("Folder already created");
		}
	}

	public Video saveVideo(Video video, MultipartFile file, int id) {
		Optional<User> recUser = userRepository.findById(id);

		try {

			

			String filename = file.getOriginalFilename();
			String contentType = file.getContentType();
			InputStream inputStream = file.getInputStream();

			String cleanFileName = StringUtils.cleanPath(filename);
			String cleanFolder = StringUtils.cleanPath(DIR);

			Path path = Paths.get(cleanFolder, cleanFileName);
			System.out.println(contentType);
			System.out.println(path);

			Files.copy(inputStream, path, StandardCopyOption.REPLACE_EXISTING);

			video.setContentType(contentType);
			video.setFilePath(path.toString());
			
			User dbUser = recUser.get();
			dbUser.getVideos().add(video);
			video.setUser(dbUser);
			

			return videoRepository.save(video);

		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	
	public Video updateVideoDetails(int id, Video video, String videoId) {
		Optional<Video> recVideo = videoRepository.findById(videoId);
		Optional<User> recUser = userRepository.findById(id);
		if(recVideo.isPresent()) {
			
			User dbUser = recUser.get();
			dbUser.getVideos().add(video);
			video.setUser(dbUser);
			
			return videoRepository.save(video);
			
		}else {
			return null; 
		}
	}
	
	public List<Video> getVideosAll(){
		return videoRepository.findAll();
	}
	
	public Video getVideoById(String id) {
		Video video = videoRepository.findById(id).orElseThrow(()-> new RuntimeException("video not found"));
		return video; 
	}
	
	public List<Video> getVideoByUserIdNumber(int id) {
		List<Video> videos =  videoRepository.getVideosByUserId(id);
		
		return videos; 
	}
	
	public List<Video> getVideosbyEmailandPass(String email, String pass){
		return videoRepository.getVideosByUserEmailandPassword(email, pass); 
	}

}
