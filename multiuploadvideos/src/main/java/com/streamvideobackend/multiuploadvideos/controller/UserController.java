package com.streamvideobackend.multiuploadvideos.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.streamvideobackend.multiuploadvideos.dto.User;
import com.streamvideobackend.multiuploadvideos.service.UserService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin
public class UserController {
   private final UserService userService; 
   
   @PostMapping("/user")
   public User postUser(@RequestBody User user) {
	   return userService.postUser(user);
   }
   
   @GetMapping("/users")
   public List<User> seeAllUsers(){
	   return userService.getAllUsers(); 
   }
   
   
   @GetMapping("/user/{id}")
   public ResponseEntity<?> seeUserById(@PathVariable int id){
	   User user = userService.getUserById(id);
	   if(user == null) {
		   return ResponseEntity.notFound().build(); 
	   }else {
		   return ResponseEntity.ok(user);
	   }
   }
   
   
   @PostMapping("/verify-by-pass")
   public ResponseEntity<?> verifyUser(@RequestParam String email,@RequestParam String password){
	   User user = userService.verifypass(email, password);
	   if(user == null) {
		   return ResponseEntity.notFound().build();
	   }else {
		   return ResponseEntity.ok(user);
	   }
   }
   
   @DeleteMapping("/user/{id}")
   public ResponseEntity<?> eraseUserById(@PathVariable int id){
	   try {
		   userService.deleteUserById(id);
		   return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
	   }catch(EntityNotFoundException e) {
		   return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
	   }
   }
   
   
   @PatchMapping("/user/{id}")
   public ResponseEntity<?> updateUserRecord(@PathVariable int id,@RequestBody User user){
	   User updateUser = userService.updateUser(id, user);
	   if(updateUser == null) {
		   return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	   }else {
		   return ResponseEntity.ok(updateUser);
	   }
   }
}
