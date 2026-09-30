package com.user.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.user.dto.request.CreateRoleRequest;
import com.user.dto.request.CreateUserRequest;
import com.user.dto.request.UpdateRoleRequest;
import com.user.dto.request.UpdateUserRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.RoleResponse;
import com.user.dto.response.UserResponse;
import com.user.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {
	
	private final UserService userService;

	@PostMapping("/createuser")
	public ResponseEntity<UserResponse> createUser(@Valid @RequestBody  CreateUserRequest request,@RequestParam Long id){
		
		log.info("Rest Reqest : Create User");
		
		UserResponse response  = userService.createUser(request, id);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@PutMapping("/{id}/updateuser")
	public ResponseEntity<UserResponse> updateUser(@PathVariable Long id,@RequestBody UpdateUserRequest request){
		
		log.info("Rest Reqest : Update User");
		
		
		return ResponseEntity.ok(userService.updateUser(id, request));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<UserResponse> getUserById(@PathVariable Long id){
		
		log.info("Rest Request: getting user by Id");
		
		return ResponseEntity.ok(userService.getUserById(id));
	}

	@GetMapping("/getAllUsers")
	public ResponseEntity<List<UserResponse>> getAllUsers(){
		
		log.info("Rest Request: getting All Users");
		return ResponseEntity.ok(userService.getAllUsers());
	}
	
	@DeleteMapping("/{id}/deleteuser")
	public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long id){
	
		log.info("Rest Request: delete User");
		return ResponseEntity.ok(userService.deleteUser(id));
	}
	

	
}
