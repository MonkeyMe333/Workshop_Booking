package org.workshop_booking.workshop;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.workshop_booking.booking.BookingService;
import org.workshop_booking.error.ActionRefusedException;
import org.workshop_booking.error.FieldRuleException;

@Controller
@RequestMapping("/admin/workshops")
public class AdminWorkshopController {

    private final WorkshopService workshopService;
    private final BookingService bookingService;

    public AdminWorkshopController(WorkshopService workshopService, BookingService bookingService) {
        this.workshopService = workshopService;
        this.bookingService = bookingService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("workshops", workshopService.findAll());
        return "admin/workshops/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("workshopForm", new WorkshopForm());
        return "admin/workshops/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("workshopForm") WorkshopRequest request,
                         BindingResult result,
                         RedirectAttributes redirect) {
        if (!result.hasErrors()) {
            try {
                workshopService.add(request);
                redirect.addFlashAttribute("successMessage", "Workshop created.");
                return "redirect:/admin/workshops";
            } catch (FieldRuleException e) {
                result.rejectValue(e.getField(), "rule", e.getMessage());
            }
        }
        return "admin/workshops/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("workshopForm", workshopService.findById(id));
        model.addAttribute("workshopId", id);
        return "admin/workshops/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("workshopForm") WorkshopRequest request,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirect) {
        if (!result.hasErrors()) {
            try {
                workshopService.update(id, request);
                redirect.addFlashAttribute("successMessage", "Workshop updated.");
                return "redirect:/admin/workshops";
            } catch (FieldRuleException e) {
                result.rejectValue(e.getField(), "rule", e.getMessage());
            }
        }
        model.addAttribute("workshopId", id);
        return "admin/workshops/form";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            workshopService.delete(id);
            redirect.addFlashAttribute("successMessage", "Workshop deleted.");
        } catch (ActionRefusedException e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/workshops";
    }

    @GetMapping("/{id}/registrations")
    public String registrations(@PathVariable Long id, Model model) {
        model.addAttribute("workshop", workshopService.findById(id));
        model.addAttribute("registrations", bookingService.findWorkshopBookings(id));
        return "admin/workshops/registrations";
    }
}