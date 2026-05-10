package com.re.minipj.controller;

import com.re.minipj.model.LabItem;
import com.re.minipj.service.LabPortalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Controller
public class AdminController {
    private final LabPortalService service;

    public AdminController(LabPortalService service) {
        this.service = service;
    }

    @GetMapping("/admin/items")
    public String manageItems(Model model) {
        model.addAttribute("items", service.findItems());
        return "admin-items";
    }

    @GetMapping("/admin/requests")
    public String viewRequests(Model model) {
        Map<Long, LabItem> itemMap = service.findItems().stream()
                .collect(Collectors.toMap(LabItem::getId, Function.identity()));
        model.addAttribute("requests", service.findRequests());
        model.addAttribute("itemMap", itemMap);
        return "admin-requests";
    }
}
