package org.workshop_booking.app_user;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.workshop_booking.error.FieldRuleException;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Controller
public class SignupController {

    private final AppUserService service;

    public SignupController(AppUserService service) {
        this.service = service;
    }

    @GetMapping("/signup")
    public String showForm(Model model) {
        model.addAttribute("signupForm", new SignupForm("", "", "", ""));
        return "auth/signup";
    }

    @PostMapping("/signup")
    public String submit(
            @Valid @ModelAttribute("signupForm") SignupForm form,
            BindingResult result) {

        if (form.password() != null && !form.password().equals(form.confirmPassword()))
            result.rejectValue("confirmPassword", "mismatch", "Passwords do not match.");

        if (form.password().getBytes(StandardCharsets.UTF_8).length > 72)
            result.rejectValue("password", "password.tooLong", "Use aa shorter password");

        String email = form.email().strip().toLowerCase(Locale.ROOT);
        if (email.length() > 120)
            result.rejectValue("email", "email.tooLong", "Use aa shorter email");

        if (result.hasErrors())
            return "auth/signup";

        try {
            service.registerStudent(form.fullName().strip(), email, form.password());
        } catch (FieldRuleException ex) {
            if (!service.emailExists(email)) {
                throw ex;
            }
            result.rejectValue("email", "email.duplicate", "That email is already registered.");
            return "auth/signup";
        }
        return "redirect:/login";
    }
}