package com.user.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.user.dto.request.CreateBranchRequest;
import com.user.dto.request.UpdateBranchRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.BranchResponse;
import com.user.service.BranchService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/branches")
@RequiredArgsConstructor
@Slf4j
public class BranchController {

	private final BranchService branchservice;

	@PostMapping("/createbranch")
	public ResponseEntity<BranchResponse> createBranch(@Valid @RequestBody CreateBranchRequest request) {

		log.info("Rest Request : Create Branch");

		BranchResponse response = branchservice.createBranch(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PutMapping("/{id}/updatebranch")
	public ResponseEntity<BranchResponse> updateBranch(@PathVariable Long id,
			@RequestBody UpdateBranchRequest request) {

		log.info("REST Request : Update Branch {}", id);

		return ResponseEntity.ok(branchservice.updateBranch(id, request));
	}

	@GetMapping("/{id}")
	public ResponseEntity<BranchResponse> getBranchbyId(@PathVariable Long id) {

		log.info("Rest Request : Get Branch {}", id);

		return ResponseEntity.ok(branchservice.getBranchById(id));
	}

	@GetMapping("/getAllbranches")
	public ResponseEntity<List<BranchResponse>> getAllBranches() {
		
		log.info("Rest Request : get All Branches");
		
		
		return ResponseEntity.ok(branchservice.getAllBranches());
	}

	@DeleteMapping("/{id}/delete")
	public ResponseEntity<ApiResponse> deletebranch(@PathVariable Long id){
		
		log.info("Rest Request : Delete Branch");
		return ResponseEntity.ok(branchservice.deleteBranch(id));
	}
	
	@PutMapping("/{id}/activate")
	public ResponseEntity<ApiResponse> activateBranch(@PathVariable Long id) {
	   
		log.info("Rest Request : Activate Branch");
		return ResponseEntity.ok(branchservice.activateBranch(id));
	}

	@PutMapping("/{id}/deactivate")
	public ResponseEntity<ApiResponse> deactivateBranch(@PathVariable Long id) {
	  
		log.info("Rest Request : Deactivate Branch");
		
		return ResponseEntity.ok(branchservice.deactivateBranch(id));
	}
}
