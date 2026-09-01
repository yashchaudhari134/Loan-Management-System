/*
 * package com.user.serviceimpl;
 * 
 * import java.time.LocalDateTime; import java.util.ArrayList; import
 * java.util.List;
 * 
 * import org.springframework.stereotype.Service; import
 * org.springframework.transaction.annotation.Transactional;
 * 
 * import com.user.dto.request.CreatePermissionRequest; import
 * com.user.dto.request.UpdatePermissionRequest; import
 * com.user.dto.response.ApiResponse; import
 * com.user.dto.response.PermissionResponse; import com.user.entity.Branch;
 * import com.user.entity.Permission; import com.user.entity.Role; import
 * com.user.exception.ResourceNotFoundException; import
 * com.user.mapper.PermissionMapper; import com.user.repo.PermissionRepository;
 * import com.user.service.PermissionService;
 * 
 * import lombok.RequiredArgsConstructor; import lombok.extern.slf4j.Slf4j;
 * 
 * @Slf4j
 * 
 * @Transactional
 * 
 * @Service
 * 
 * @RequiredArgsConstructor public class PermissionServiceImpl implements
 * PermissionService{
 * 
 * private final PermissionMapper permissionMapper; private final
 * PermissionRepository permissionRepository;
 * 
 * @Override public PermissionResponse createPermission(CreatePermissionRequest
 * request) {
 * 
 * log.info("creating new permission" );
 * 
 * 
 * 
 * // Map Request to Entity Permission permission =
 * permissionMapper.toEntity(request);
 * 
 * // branch set Active permission.setActive(true);
 * 
 * // save branch and take branch in return permission =
 * permissionRepository.save(permission);
 * 
 * log.info("Role Successfully Created");
 * 
 * // return branchMapper return permissionMapper.toResponse(permission);
 * 
 * }
 * 
 * @Override public PermissionResponse updatePermission(Long id,
 * UpdatePermissionRequest request) {
 * 
 * log.info("Updating Permission");
 * 
 * Permission permission = permissionRepository.findById(id).orElseThrow(()->
 * new ResourceNotFoundException("Resource Not Found"));
 * permissionMapper.toResponse(permission);
 * 
 * permission.setPermissionName(request.getPermissionName());
 * permission.setDescription(request.getDescription());
 * permission.setModuleName(request.getModuleName());
 * 
 * permissionRepository.save(permission);
 * 
 * log.info("Permission Updated Successfully"); return
 * permissionMapper.toResponse(permission); }
 * 
 * @Override public PermissionResponse getPermissionById(Long id) {
 * 
 * log.info("Finding Permission By Id");
 * 
 * Permission permission = permissionRepository.findById(id) .orElseThrow(() ->
 * new ResourceNotFoundException("Branch with given id not exist"));
 * 
 * return permissionMapper.toResponse(permission);
 * 
 * }
 * 
 * @Override public List<PermissionResponse> getAllPermissions() {
 * 
 * log.info("getting all permissions");
 * 
 * List<Permission> permissions = permissionRepository.findAll();
 * 
 * List<PermissionResponse> permissionlist = new ArrayList<>();
 * 
 * for(Permission p : permissions) {
 * permissionlist.add(permissionMapper.toResponse(p)); } return permissionlist;
 * }
 * 
 * @Override public ApiResponse deletePermission(Long id) {
 * 
 * Permission permission = permissionRepository.findById(id).orElseThrow(() ->
 * new ResourceNotFoundException("Resource Not Found"));
 * 
 * permission.setActive(false);
 * 
 * permissionRepository.save(permission);
 * 
 * log.info("permission deleted Successfully"); return new
 * ApiResponse(200,"permission deleted",LocalDateTime.now()); }
 * 
 * @Override public ApiResponse activatePermission(Long id) {
 * 
 * 
 * Permission permission = permissionRepository.findById(id).orElseThrow(() ->
 * new ResourceNotFoundException("Resource Not Found"));
 * 
 * permission.setActive(true);
 * 
 * permissionRepository.save(permission);
 * 
 * log.info("permission activated Successfully"); return new
 * ApiResponse(200,"permission activated",LocalDateTime.now());
 * 
 * }
 * 
 * @Override public ApiResponse deactivatePermission(Long id) {
 * 
 * 
 * Permission permission = permissionRepository.findById(id).orElseThrow(() ->
 * new ResourceNotFoundException("Resource Not Found"));
 * 
 * permission.setActive(false);
 * 
 * permissionRepository.save(permission);
 * 
 * log.info("permission deleted Successfully"); return new
 * ApiResponse(200,"permission deactivated",LocalDateTime.now()); }
 * 
 * 
 * }
 */