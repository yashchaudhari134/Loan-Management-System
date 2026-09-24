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
import org.springframework.web.bind.annotation.RestController;

import com.user.dto.request.CreateRoleRequest;
import com.user.dto.request.UpdateRoleRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.RoleResponse;
import com.user.service.RoleService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("api/v1/roles")
@RequiredArgsConstructor
@Slf4j
public class RoleController {

	private final RoleService roleService;

	@PostMapping("/createrole")
	public ResponseEntity<RoleResponse> createRole(@Valid @RequestBody  CreateRoleRequest request){
		
		log.info("Rest Reqest : Create Role");
		
		RoleResponse response  = roleService.createRole(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@PutMapping("/{id}/updaterole")
	public ResponseEntity<RoleResponse> updateRole(@PathVariable Long id,@RequestBody UpdateRoleRequest request){
		
		log.info("Rest Reqest : Update Role");
		
		
		return ResponseEntity.ok(roleService.updateRole(id, request));
	}
	
	@GetMapping("/getRoleById")
	public ResponseEntity<RoleResponse> getRoleById(@PathVariable Long id){
		
		log.info("Rest Request: getting role by Id");
		
		return ResponseEntity.ok(roleService.getRoleById(id));
	}

	@GetMapping("/getAllRoles")
	public ResponseEntity<List<RoleResponse>> getAllRoles(){
		
		log.info("Rest Request: getting All Roles");
		return ResponseEntity.ok(roleService.getAllRoles());
	}
	
	@DeleteMapping("/{id}/deleteRole")
	public ResponseEntity<ApiResponse> deleteRole(@PathVariable Long id){
	
		log.info("Rest Request: delete Role");
		return ResponseEntity.ok(roleService.deleteRole(id));
	}
	
	@PutMapping("/{id}/activate")
	public ResponseEntity<ApiResponse> activateRole(@PathVariable Long id){
		
		log.info("Rest Request: activate Role");
		return ResponseEntity.ok(roleService.activateRole(id));
	}
	
	@PutMapping("/{id}/deactivate")
	public ResponseEntity<ApiResponse> deactivateRole(@PathVariable Long id){
		
		log.info("Rest Request : Deactivate Role");
		return ResponseEntity.ok(roleService.deactivateRole(id));
	}
	
}
