package com.user.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.user.entity.Address;


@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

}