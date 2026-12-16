package org.workshop_booking.app_user;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.workshop_booking.error.FieldRuleException;

@Controller
public class SignupController {

    private final AppUserService appUserService;

    public SignupController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @GetMapping("/signup")
    public String showForm(Model model) {
        model.addAttribute("signupForm", new SignupForm());
        return "auth/signup";
    }

    @PostMapping("/signup")
    public String submit(@Valid @ModelAttribute("signupForm") SignupForm form,
                         BindingResult result,
                         RedirectAttributes redirect) {
        if (form.getPassword() != null && !form.getPassword().equals(form.getConfirmPassword())) {
            result.rejectValue("confirmPassword", "mismatch", "Passwords do not match.");
        }
        if (result.hasErrors()) {
            return "auth/signup";
        }
        try {
            appUserService.registerStudent(form);
        } catch (FieldRuleException e) {
            result.rejectValue(e.getField(), "rule", e.getMessage());
            return "auth/signup";
        }
        redirect.addFlashAttribute("successMessage", "Account created. You can now log in.");
        return "redirect:/signup";
    }
}