package com.user.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.user.dto.request.CreateUserRequest;
import com.user.dto.request.UpdateUserRequest;
import com.user.dto.request.UserRegistrationRequest;
import com.user.dto.response.UserResponse;
import com.user.dto.response.UserSummaryResponse;
import com.user.entity.User;



@Mapper(componentModel = "spring",
        uses = {
                RoleMapper.class,
                BranchMapper.class,
                AddressMapper.class
        })
public interface UserMapper {  

    User toEntity(CreateUserRequest request);

    User toEntity(UpdateUserRequest request);

    @Mapping(target = "fullName",
            expression = "java(user.getFirstName() + \" \" + user.getLastName())")
    UserResponse toResponse(User user);

    @Mapping(target = "fullName",
            expression = "java(user.getFirstName() + \" \" + user.getLastName())")
    UserSummaryResponse toSummary(User user);

    List<UserResponse> toResponseList(List<User> users);

}
