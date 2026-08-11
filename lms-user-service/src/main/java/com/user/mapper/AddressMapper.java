package com.user.mapper;

import org.mapstruct.Mapper;

import com.user.dto.response.AddressResponse;
import com.user.entity.Address;


@Mapper(componentModel = "spring")
public interface AddressMapper {

    AddressResponse toResponse(Address address);

}