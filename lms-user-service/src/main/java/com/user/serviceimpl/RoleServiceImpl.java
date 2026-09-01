/*
 * package com.user.serviceimpl;
 * 
 * import java.time.LocalDateTime; import java.util.ArrayList; import
 * java.util.List;
 * 
 * import org.springframework.stereotype.Service; import
 * org.springframework.transaction.annotation.Transactional;
 * 
 * import com.user.dto.request.CreateRoleRequest; import
 * com.user.dto.request.UpdateRoleRequest; import
 * com.user.dto.response.ApiResponse; import com.user.dto.response.RoleResponse;
 * import com.user.entity.Branch; import com.user.entity.Role; import
 * com.user.exception.DuplicateResourceException; import
 * com.user.exception.ResourceNotFoundException; import
 * com.user.mapper.BranchMapper; import com.user.mapper.RoleMapper; import
 * com.user.repo.BranchRepository; import com.user.repo.RoleRepository; import
 * com.user.service.RoleService;
 * 
 * import lombok.RequiredArgsConstructor; import lombok.extern.slf4j.Slf4j;
 * 
 * @Service
 * 
 * @Transactional
 * 
 * @Slf4j
 * 
 * @RequiredArgsConstructor public class RoleServiceImpl implements RoleService{
 * 
 * private final RoleRepository roleRepository; private final RoleMapper
 * roleMapper;
 * 
 * @Override public RoleResponse createRole(CreateRoleRequest request) {
 * 
 * log.info("creating new role with name {}",request.getRoleName());
 * 
 * 
 * 
 * // Map Request to Entity Role role = roleMapper.toEntity(request);
 * 
 * // branch set Active role.setActive(true);
 * 
 * // save branch and take branch in return role = roleRepository.save(role);
 * 
 * log.info("Role Successfully Created");
 * 
 * // return branchMapper return roleMapper.toResponse(role);
 * 
 * 
 * }
 * 
 * @Override public RoleResponse updateRole(Long id, UpdateRoleRequest request)
 * {
 * 
 * log.info("Updating role");
 * 
 * Role role = roleRepository.findById(id).orElseThrow(() -> new
 * ResourceNotFoundException("Resource not found"));
 * roleMapper.toResponse(role);
 * 
 * if(roleRepository.existsByRoleName(request.getRoleName())) { throw new
 * DuplicateResourceException("Role name already exists"); }
 * role.setRoleName(request.getRoleName());
 * role.setDescription(request.getDescription());
 * 
 * roleRepository.save(role);
 * 
 * log.info("role updated Successfully"); return roleMapper.toResponse(role); }
 * 
 * @Override public RoleResponse getRoleById(Long id) {
 * 
 * log.info("finding role by id");
 * 
 * Role role = roleRepository.findById(id).orElseThrow(() -> new
 * ResourceNotFoundException("Resource not Found"));
 * 
 * return roleMapper.toResponse(role);
 * 
 * }
 * 
 * @Override public List<RoleResponse> getAllRoles() {
 * 
 * log.info("Fetching all roles");
 * 
 * List<Role> lists = roleRepository.findAll();
 * 
 * List<RoleResponse> response = new ArrayList();
 * 
 * for(Role L : lists) { response.add(roleMapper.toResponse(L)); }
 * 
 * return response; }
 * 
 * @Override public ApiResponse deleteRole(Long id) {
 * 
 * log.info("Deleting Role with id {}", id);
 * 
 * 
 * Role role = roleRepository.findById(id).orElseThrow(() -> new
 * ResourceNotFoundException("Role with given Id not found"));
 * 
 * roleRepository.delete(role);
 * 
 * log.info("Role Deleted Sucessfully");
 * 
 * 
 * 
 * return new ApiResponse(200,"role deleted successfully",LocalDateTime.now());
 * }
 * 
 * @Override public ApiResponse activateRole(Long id) { Role role =
 * roleRepository.findById(id) .orElseThrow(() -> new
 * ResourceNotFoundException("role with these given id not exist"));
 * 
 * role.setActive(true);
 * 
 * roleRepository.save(role);
 * 
 * log.info("Role with given Id Successfully activated");
 * 
 * return new ApiResponse(200, "role activated successfully",
 * LocalDateTime.now()); }
 * 
 * @Override public ApiResponse deactivateRole(Long id) {
 * 
 * Role role = roleRepository.findById(id) .orElseThrow(() -> new
 * ResourceNotFoundException("role with these given id not exist"));
 * 
 * role.setActive(false);
 * 
 * roleRepository.save(role);
 * 
 * log.info("Role with given Id Successfully deactivated");
 * 
 * return new ApiResponse(200, "role deactivated successfully",
 * LocalDateTime.now());
 * 
 * }
 * 
 * 
 * 
 * }
 */