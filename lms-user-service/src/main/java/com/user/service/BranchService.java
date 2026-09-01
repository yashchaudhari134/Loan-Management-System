package com.user.service;

import java.util.List;

import com.user.dto.request.CreateBranchRequest;
import com.user.dto.request.UpdateBranchRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.BranchResponse;

public interface BranchService {

	public BranchResponse createBranch(CreateBranchRequest request);
	
	public BranchResponse updateBranch(Long id, UpdateBranchRequest request);
	
	public BranchResponse getBranchById(Long id);
	
	public List<BranchResponse> getAllBranches();
	
	public ApiResponse deleteBranch(Long id);
	
	public ApiResponse activateBranch(Long id);
	
	public ApiResponse deactivateBranch(Long id);
}

