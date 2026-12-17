package org.workshop_booking.workshop;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.workshop_booking.app_user.AppUser;
import org.workshop_booking.booking.BookingService;
import org.workshop_booking.error.ActionRefusedException;

@Controller
@RequestMapping("/workshops")
public class WorkshopPageController {

    private final WorkshopService workshopService;
    private final BookingService bookingService;

    public WorkshopPageController(WorkshopService workshopService, BookingService bookingService) {
        this.workshopService = workshopService;
        this.bookingService = bookingService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("workshops", workshopService.findUpcoming());
        return "workshops/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id,
                         @AuthenticationPrincipal AppUser user,
                         Model model) {
        Long studentId = user == null ? null : user.getId();
        model.addAttribute("workshop", workshopService.findDetail(id, studentId));
        return "workshops/detail";
    }

    @PostMapping("/{id}/book")
    public String book(@PathVariable Long id,
                       @AuthenticationPrincipal AppUser user,
                       RedirectAttributes redirect) {
        try {
            bookingService.book(id, user.getId());
        } catch (ActionRefusedException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/workshops/" + id;
        }
        redirect.addFlashAttribute("successMessage", "Your seat is booked.");
        return "redirect:/bookings";
    }
}