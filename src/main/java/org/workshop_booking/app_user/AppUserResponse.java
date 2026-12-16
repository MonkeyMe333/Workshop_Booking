package org.workshop_booking.app_user;

public record AppUserResponse(Long id, String fullName, String email, String password, Role role) {
    public static AppUserResponse from(AppUser appUser) {
	return new AppUserResponse(
		appUser.getId(),
		appUser.getFullName(),
		appUser.getEmail(),
		appUser.getPasswordHash(),
		appUser.getRole()
	);
    }
}
