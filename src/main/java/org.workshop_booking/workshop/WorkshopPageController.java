package org.workshop_booking.workshop;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WorkshopPageController {

    private final WorkshopService service;

    public WorkshopPageController(WorkshopService service) {
        this.service = service;
    }

    @GetMapping("/workshops")
    public String list(Model model) {
        model.addAttribute("workshops", service.findAll());
        return "workshops/list";
    }
}
