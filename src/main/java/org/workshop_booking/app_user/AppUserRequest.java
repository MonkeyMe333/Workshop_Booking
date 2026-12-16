package org.workshop_booking.app_user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AppUserRequest(
	@NotBlank(message = "Must not be blank.")
	@Size(max = 100, message = "must not exceed {max} characters.")
	String fullName,

	@NotBlank(message = "Must not be blank.")
	@Size(max = 120, message = "must not exceed {max} characters.")
	@Email
	String email,

	@NotBlank(message = "Must not be blank.")
	@Size(min = 8, max = 100, message = "must not exceed {max} characters.")
	String password,

	@NotNull(message = "Must not be blank.")
	Role role
) {
}
