package com.user.mapper;

import org.mapstruct.Mapper;

import com.user.dto.request.CreateBranchRequest;
import com.user.dto.request.UpdateBranchRequest;
import com.user.dto.response.BranchResponse;
import com.user.entity.Branch;


@Mapper(componentModel = "spring")
public interface BranchMapper {

    Branch toEntity(CreateBranchRequest request);

    Branch toEntity(UpdateBranchRequest request);

    BranchResponse toResponse(Branch branch);

}
