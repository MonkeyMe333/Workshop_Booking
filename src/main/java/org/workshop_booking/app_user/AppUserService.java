package org.workshop_booking.app_user;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AppUserService {
    private static final Logger log = LoggerFactory.getLogger(AppUserService.class);
    private final AppUserRepository repository;
    private final PasswordEncoder encoder;

    public AppUserService(AppUserRepository repository, PasswordEncoder encoder) {
	this.repository = repository;
	this.encoder = encoder;
    }

    public boolean emailExists(String email) {
	return repository.existsByEmailIgnoreCase(email);
    }

    public void registerStudent(String fullName, String email, String password) {
	String passwordHash = encoder.encode(password);
	repository.save(new AppUser(fullName, email, passwordHash, Role.STUDENT)
	);
    }
}
