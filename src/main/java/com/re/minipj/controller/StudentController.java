package com.re.minipj.controller;

import com.re.minipj.model.BorrowRequest;
import com.re.minipj.model.LabItem;
import com.re.minipj.service.LabPortalService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StudentController {
    private final LabPortalService service;

    public StudentController(LabPortalService service) {
        this.service = service;
    }

    @GetMapping({"/", "/items"})
    public String listItems(Model model) {
        model.addAttribute("items", service.findItems());
        return "items";
    }

    @GetMapping("/items/{itemId}/borrow")
    public String showBorrowForm(@PathVariable("itemId") Long itemId, Model model) {
        LabItem item = findItem(itemId);
        if (!model.containsAttribute("borrowRequest")) {
            BorrowRequest request = new BorrowRequest();
            request.setItemId(itemId);
            request.setQuantity(item.isLab() ? 1 : null);
            model.addAttribute("borrowRequest", request);
        }
        model.addAttribute("item", item);
        return "borrow-form";
    }

    @PostMapping("/items/{itemId}/borrow")
    public String submitBorrowForm(@PathVariable("itemId") Long itemId,
                                   @Valid @ModelAttribute("borrowRequest") BorrowRequest borrowRequest,
                                   BindingResult bindingResult,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        LabItem item = findItem(itemId);
        borrowRequest.setItemId(itemId);
        if (item.isLab()) {
            borrowRequest.setQuantity(1);
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("item", item);
            return "borrow-form";
        }

        service.createRequest(borrowRequest);
        redirectAttributes.addFlashAttribute("successMessage", "Đăng ký thành công. Quản lý Lab sẽ kiểm tra và chuẩn bị tài nguyên.");
        return "redirect:/items";
    }

    private LabItem findItem(Long itemId) {
        return service.findItem(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy thiết bị hoặc phòng Lab."));
    }
}
