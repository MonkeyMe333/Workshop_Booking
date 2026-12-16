package org.workshop_booking.booking;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.workshop_booking.app_user.AppUserDetails;
import org.workshop_booking.error.ActionRefusedException;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public String list(@AuthenticationPrincipal AppUserDetails user, Model model) {
        model.addAttribute("bookings", bookingService.findForStudent(user.getId()));
        return "bookings/list";
    }

    @PostMapping("/{id}/cancel")
    public String cancel(@PathVariable Long id,
                         @AuthenticationPrincipal AppUserDetails user,
                         RedirectAttributes redirect) {
        try {
            bookingService.cancel(id, user.getId());
        } catch (ActionRefusedException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/bookings";
        }
        redirect.addFlashAttribute("successMessage", "Your booking has been cancelled.");
        return "redirect:/bookings";
    }
}