package com.user.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.user.entity.Permission;
import com.user.util.PermissionType;



@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {

    boolean existsByPermissionName(PermissionType permissionName);

    Optional<Permission> findByPermissionName(PermissionType permissionName);

}
