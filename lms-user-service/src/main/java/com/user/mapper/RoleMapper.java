package com.user.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.user.dto.request.CreateRoleRequest;
import com.user.dto.request.UpdateRoleRequest;
import com.user.dto.response.RoleResponse;
import com.user.entity.Role;


@Mapper(componentModel = "spring")
public interface RoleMapper {

    Role toEntity(CreateRoleRequest request);

    Role toEntity(UpdateRoleRequest request);

    RoleResponse toResponse(Role role);

    List<RoleResponse> toResponseList(List<Role> roles);

}