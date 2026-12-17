package org.workshop_booking.app_user;

import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AppUserService {
    private final AppUserRepository repository;
    private final PasswordEncoder encoder;

    public AppUserService(AppUserRepository repository, PasswordEncoder encoder) {
	this.repository = repository;
	this.encoder = encoder;
    }

    @Transactional
    public AppUserResponse registerStudent(SignupForm form) {
	String passwordHash = encoder.encode(form.getPassword());
	return AppUserResponse.from(
		new AppUser(
			form.getFullName(),
			form.getEmail(),
			passwordHash,
			Role.STUDENT
		)
	);
    }

    @Transactional
    public AppUserResponse registerAdmin(SignupForm form) {
	String passwordHash = encoder.encode(form.getPassword());
	return AppUserResponse.from(
		new AppUser(
			form.getFullName(),
			form.getEmail(),
			passwordHash,
			Role.ADMIN
		)
	);
    }

    public List<AppUserResponse> findAll() {
	return repository.findAll(Sort.by("id"))
		.stream()
		.map(AppUserResponse::from)
		.toList();
    }
}
