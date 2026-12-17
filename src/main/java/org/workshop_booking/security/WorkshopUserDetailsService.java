package org.workshop_booking.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.workshop_booking.app_user.AppUser;
import org.workshop_booking.app_user.AppUserRepository;

@Service
public class WorkshopUserDetailsService implements UserDetailsService{
    private final AppUserRepository repository;

    public WorkshopUserDetailsService(AppUserRepository repository) {
	this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
	AppUser appUser = repository.findByEmailIgnoreCase(email.strip())
		.orElseThrow(() -> new UsernameNotFoundException(email));
	return User
		.withUsername(appUser.getEmail())
		.password(appUser.getPasswordHash())
		.roles(appUser.getRole().name())
		.build();
    }
}
