package com.user.serviceimpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.user.dto.request.CreateBranchRequest;
import com.user.dto.request.UpdateBranchRequest;
import com.user.dto.response.ApiResponse;
import com.user.dto.response.BranchResponse;
import com.user.entity.Branch;
import com.user.exception.DuplicateResourceException;
import com.user.exception.ResourceNotFoundException;
import com.user.mapper.BranchMapper;
import com.user.repo.BranchRepository;
import com.user.service.BranchService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

	private final BranchRepository branchRepository;
	private final BranchMapper branchMapper;

	@Override
	public BranchResponse createBranch(CreateBranchRequest request) {

		log.info("creating new branch with branch code {}", request.getBranchCode());

		// check branch code already exists
		if (branchRepository.existsByBranchCode(request.getBranchCode())) {
			throw new DuplicateResourceException("branch code already exist:");
		}

		// check if IFSC already exists
		if (branchRepository.existsByIfscCode(request.getIfscCode())) {
			throw new DuplicateResourceException("IFSC already exist:");
		}

		// check email
		if (branchRepository.existsByEmail(request.getEmail())) {
			throw new DuplicateResourceException("email already exists:");
		}

		// check phone number
		if (branchRepository.existsByPhoneNumber(request.getPhoneNumber())) {
			throw new DuplicateResourceException("phone number already exists");
		}

		// Map Request to Entity
		Branch branch = branchMapper.toEntity(request);

		// branch set Active
		branch.setActive(true);

		// save branch and take branch in return
		branch = branchRepository.save(branch);

		log.info("Branch Successfully Created");

		// return branchMapper
		return branchMapper.toResponse(branch);

	}

	@Override
	public BranchResponse updateBranch(Long id, UpdateBranchRequest request) {

		log.info("Updating Branch");

		// find by Id
		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch with given Id not found" + id));
		branchMapper.toResponse(branch);

		// check if IFSC code already exists
		if (branchRepository.existsByIfscCode(request.getIfscCode())) {
			throw new DuplicateResourceException("IFSC code already exists");
		}

		// check if email already exists
		if (branchRepository.existsByEmail(request.getEmail())) {
			throw new DuplicateResourceException("Email Id Already exists");
		}
		// check if phone number already exists
		if (branchRepository.existsByPhoneNumber(request.getPhoneNumber())) {
			throw new DuplicateResourceException("Phone Number Already Exists");
		}

		// update branch details
		// branch.setBranchCode(request.getb);
		branch.setBranchName(request.getBranchName());
		branch.setEmail(request.getEmail());
		branch.setPhoneNumber(request.getPhoneNumber());
		branch.setManagerName(request.getManagerName());
		branch.setAddressLine1(request.getAddressLine1());
		branch.setAddressLine2(request.getAddressLine2());
		branch.setCity(request.getCity());
		branch.setState(request.getState());
		branch.setCountry(request.getCountry());
		branch.setPinCode(request.getPinCode());

		// save updated branch
		branchRepository.save(branch);

		log.info("branch Updated Successfully");
		return branchMapper.toResponse(branch);
	}

	@Override
	@Transactional(readOnly = true)
	public BranchResponse getBranchById(Long id) {

		log.info("Finding Branch By Id");

		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch with given id not exist"));

		return branchMapper.toResponse(branch);
	}

	@Override
	@Transactional(readOnly = true)
	public List<BranchResponse> getAllBranches() {

		log.info("Fetching all branches by Id");

		// fetch all branches
		List<Branch> branches = branchRepository.findAll();

		// convert branches to response list

		List<BranchResponse> response = new ArrayList();
		for (Branch b : branches) {
			response.add(branchMapper.toResponse(b));
		}

		// return branch response list
		// returning list of response
		return response;

	}

	@Override
	public ApiResponse deleteBranch(Long id) {
		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch with given id not exist"));

		branch.setActive(false); // soft delete

		branchRepository.save(branch);

		log.info("branch with given Id deleted Successfully {} ", id);

		return new ApiResponse(200, "Branch deleted Successfully", LocalDateTime.now());
	}

	@Override
	public ApiResponse activateBranch(Long id) {
		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch with these given id not exist"));

		branch.setActive(true);

		branchRepository.save(branch);

		log.info("branch with given Id Successfully activated");

		return new ApiResponse(200, "Branch activated Successfully", LocalDateTime.now());
	}

	@Override
	public ApiResponse deactivateBranch(Long id) {
		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch with these given id not exist"));

		branch.setActive(false);

		branchRepository.save(branch);

		log.info("branch with given Id Successfully activated");

		return new ApiResponse(200, "Branch deleted Successfully", LocalDateTime.now());
	
	}

}
