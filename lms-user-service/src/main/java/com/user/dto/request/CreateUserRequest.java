
package com.user.dto.request;

	import java.time.LocalDate;
	import java.util.Set;

	import javax.validation.constraints.Email;
	import javax.validation.constraints.NotBlank;
	import javax.validation.constraints.NotNull;
	import javax.validation.constraints.Pattern;
	import javax.validation.constraints.Size;

	import com.user.util.Gender;

	import lombok.AllArgsConstructor;
	import lombok.Builder;
	import lombok.Data;
	import lombok.NoArgsConstructor;

	@Data
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public class CreateUserRequest {

	    @NotBlank(message = "First name is required")
	    @Size(max = 50, message = "First name cannot exceed 50 characters")
	    private String firstName;

	    @Size(max = 50, message = "Middle name cannot exceed 50 characters")
	    private String middleName;

	    @NotBlank(message = "Last name is required")
	    @Size(max = 50, message = "Last name cannot exceed 50 characters")
	    private String lastName;

	    @NotBlank(message = "Email is required")
	    @Email(message = "Invalid email address")
	    @Size(max = 100, message = "Email cannot exceed 100 characters")
	    private String email;

	    @NotBlank(message = "Mobile number is required")
	    @Pattern(
	            regexp = "^[6-9]\\d{9}$",
	            message = "Invalid mobile number")
	    private String mobileNumber;

	    @NotBlank(message = "Password is required")
	    @Size(min = 8, max = 100, message = "Password must be between 8 and 100 characters")
	    private String password;

	    @NotNull(message = "Date of birth is required")
	    private LocalDate dateOfBirth;

	    @NotNull(message = "Gender is required")
	    private Gender gender;

	    @Pattern(
	            regexp = "^[0-9]{12}$",
	            message = "Invalid Aadhaar number")
	    private String aadhaarNumber;

	    @Pattern(
	            regexp = "^[A-Z]{5}[0-9]{4}[A-Z]$",
	            message = "Invalid PAN number")
	    private String panNumber;

	    @Size(max = 255, message = "Profile photo path cannot exceed 255 characters")
	    private String profilePhoto;

	    @NotNull(message = "Branch ID is required")
	    private Long branchId;

	    private Set<Long> roleIds;
	}

