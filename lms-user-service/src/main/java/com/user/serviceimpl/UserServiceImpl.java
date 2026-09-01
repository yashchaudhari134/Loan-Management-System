/*
 * package com.user.serviceimpl;
 * 
 * import java.time.LocalDateTime; import java.util.ArrayList; import
 * java.util.List;
 * 
 * import javax.transaction.Transactional;
 * 
 * import org.springframework.stereotype.Service;
 * 
 * import com.user.dto.request.CreateBranchRequest; import
 * com.user.dto.request.CreateUserRequest; import
 * com.user.dto.request.UpdateUserRequest; import
 * com.user.dto.response.ApiResponse; import
 * com.user.dto.response.BranchResponse; import
 * com.user.dto.response.UserResponse; import com.user.entity.Branch; import
 * com.user.entity.User; import com.user.exception.DuplicateResourceException;
 * import com.user.exception.ResourceNotFoundException; import
 * com.user.mapper.UserMapper; import com.user.repo.UserRepository; import
 * com.user.service.UserService;
 * 
 * import lombok.RequiredArgsConstructor; import lombok.extern.slf4j.Slf4j;
 * 
 * @Service
 * 
 * @Slf4j
 * 
 * @Transactional
 * 
 * @RequiredArgsConstructor public class UserServiceImpl implements UserService{
 * 
 * public final UserRepository userRepository; public final UserMapper
 * userMapper;
 * 
 * public UserResponse createUser(CreateUserRequest request,Long id) {
 * 
 * userRepository.existsById(id);
 * 
 * log.info("Creating User");
 * 
 * if(userRepository.existsByAadhaarNumber(request.getAadhaarNumber())) { new
 * DuplicateResourceException("aadhar number already exists"); }
 * 
 * if(userRepository.existsByEmail(request.getEmail())) { new
 * DuplicateResourceException("email id already exists"); }
 * 
 * if(userRepository.existsByMobileNumber(request.getMobileNumber())) { new
 * DuplicateResourceException("mobile number already exists"); }
 * 
 * if(userRepository.existsByPanNumber(request.getPanNumber())) { new
 * DuplicateResourceException("pan number already exists"); }
 * 
 * User user = userMapper.toEntity(request);
 * 
 * user.setActive(true);
 * 
 * user = userRepository.save(user);
 * 
 * log.info("User created Succesfully");
 * 
 * return userMapper.toResponse(user); }
 * 
 * 
 * 
 * @Override public UserResponse updateUser(Long id, UpdateUserRequest request)
 * {
 * 
 * log.info("Updating User");
 * 
 * // find by Id User user = userRepository.findById(id) .orElseThrow(() -> new
 * ResourceNotFoundException("Branch with given Id not found" + id));
 * userMapper.toResponse(user);
 * 
 * 
 * // check if email already exists if
 * (userRepository.existsByEmail(request.getEmail())) { throw new
 * DuplicateResourceException("Email Id Already exists"); } // check if phone
 * number already exists if
 * (userRepository.existsByMobileNumber(request.getMobileNumber())) { throw new
 * DuplicateResourceException("Phone Number Already Exists"); }
 * 
 * 
 * user.setMobileNumber(request.getMobileNumber());
 * user.setEmail(request.getEmail());
 * 
 * User user1 = userRepository.save(user);
 * 
 * log.info("User Updated Succesfully");
 * 
 * return userMapper.toResponse(user1); }
 * 
 * @Override public UserResponse getUserById(Long id) {
 * 
 * log.info("Finding user by id");
 * 
 * User user = userRepository.findById(id).orElseThrow(() -> new
 * ResourceNotFoundException("Resource Not found"));
 * 
 * return userMapper.toResponse(user);
 * 
 * }
 * 
 * @Override public List<UserResponse> getAllUsers() {
 * 
 * List<User> users = userRepository.findAll();
 * 
 * List<UserResponse> response = new ArrayList<>();
 * 
 * for(User u : users) { response.add(userMapper.toResponse(u)); } return
 * response;
 * 
 * }
 * 
 * @Override public ApiResponse deleteUser(Long id) {
 * 
 * User user = userRepository.findById(id) .orElseThrow(() -> new
 * ResourceNotFoundException("Branch with given id not exist"));
 * 
 * user.setActive(false); // soft delete
 * 
 * userRepository.save(user);
 * 
 * log.info("branch with given Id deleted Successfully {} ", id);
 * 
 * return new ApiResponse(200, "user deleted Successfully",
 * LocalDateTime.now());
 * 
 * 
 * }
 * 
 * 
 * 
 * 
 * }
 */