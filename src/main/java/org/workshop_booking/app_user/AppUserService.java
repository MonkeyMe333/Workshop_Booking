package org.workshop_booking.app_user;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AppUserService {
    private final AppUserRepository repository;

    public AppUserService(AppUserRepository repository) {
	this.repository = repository;
    }

    @Transactional
    public AppUserResponse registerStudent(SignupForm form) {
	AppUser user = new AppUser(
		form.getFullName(),
		form.getEmail(),
		form.getPassword(),
		Role.STUDENT
	);
	return AppUserResponse.from(repository.save(user));
    }

    @Transactional
    public AppUserResponse registerAdmin(SignupForm form) {
	AppUser user = new AppUser(
		form.getFullName(),
		form.getEmail(),
		form.getPassword(),
		Role.ADMIN
	);
	return AppUserResponse.from(repository.save(user));
    }
}
