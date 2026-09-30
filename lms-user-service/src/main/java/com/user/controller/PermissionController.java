package com.user.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity.BodyBuilder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.dto.request.CreatePermissionRequest;
import com.user.dto.request.UpdatePermissionRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.PermissionResponse;
import com.user.service.PermissionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("api/v1/permissions")
@RequiredArgsConstructor
@Slf4j
public class PermissionController {

	private final PermissionService permissionService;

	@PostMapping("/createPermission")
	public ResponseEntity<PermissionResponse> createPermission(@Valid @RequestBody CreatePermissionRequest request){
		
		log.info("Rest Request : Create Permission");							//
		
		PermissionResponse response = permissionService.createPermission(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
		 
	}
	
	@PutMapping("/{id}/updatePermission")
	public ResponseEntity<PermissionResponse> updatePermission(@PathVariable Long id, @Valid @RequestBody UpdatePermissionRequest request){
		
		log.info("Rest Request : Update Permission {}",id);
		
		return ResponseEntity.ok(permissionService.updatePermission(id, request));
	}

	@GetMapping("/{id}")
	public ResponseEntity<PermissionResponse> getPermissionById(@PathVariable Long id){
		
		log.info("Rest Request : Get Permission By Id {}",id);
		
		return ResponseEntity.ok(permissionService.getPermissionById(id));
	}
	
	@GetMapping("/getAllPermissions")
	public ResponseEntity<List<PermissionResponse>> getAllPermissions(){
		
		log.info("Rest Request : Get All Permissions");
		
		return ResponseEntity.ok(permissionService.getAllPermissions());
	}
	
	@DeleteMapping("/{id}/delete")
	public ResponseEntity<ApiResponse> deletePermission(@PathVariable Long id){
		
		log.info("Rest Request : Delete Permission");
		return ResponseEntity.ok(permissionService.deletePermission(id));
	}
	
	@PutMapping("/{id}/activate")
	public ResponseEntity<ApiResponse> activatePermission(@PathVariable Long id){
		
		log.info("Rest Request: Activate Permission");
		
		return ResponseEntity.ok(permissionService.activatePermission(id));
	}
	
	@PutMapping("/{id}/deactivate")
	public ResponseEntity<ApiResponse> deactivatePermission(@PathVariable Long id){
		
		log.info("Rest Request: Deactivate Permission");
		return ResponseEntity.ok(permissionService.deactivatePermission(id));
	}


}
