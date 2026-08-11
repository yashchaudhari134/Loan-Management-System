package com.user.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Service;

import com.user.dto.request.CreatePermissionRequest;
import com.user.dto.request.UpdatePermissionRequest;
import com.user.dto.response.PermissionResponse;
import com.user.entity.Permission;


@Mapper(componentModel = "spring")
@Service
public interface PermissionMapper {

    Permission toEntity(CreatePermissionRequest request);

    Permission toEntity(UpdatePermissionRequest request);

    PermissionResponse toResponse(Permission permission);

    List<PermissionResponse> toResponseList(List<Permission> permissions);

}