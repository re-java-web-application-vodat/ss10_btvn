package com.btvn_ss10.controller;

import com.btvn_ss10.model.DeviceOrder;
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
public class OrderController {

    @GetMapping("/borrow/{deviceId}")
    public String showForm(@PathVariable String deviceId, Model model) {
        model.addAttribute("order", new DeviceOrder());
        model.addAttribute("deviceId", deviceId);
        return "borrow-form";
    }

    @PostMapping("/borrow/submit")
    public String processForm(@Valid @ModelAttribute("order") DeviceOrder order,
                              BindingResult result,
                              RedirectAttributes ra,
                              Model model) {

        // Logic so sánh ngày (VAL-02)
        if (order.getBorrowDate() != null && order.getReturnDate() != null) {
            if (!order.getReturnDate().isAfter(order.getBorrowDate())) {
                result.rejectValue("returnDate", "error.date", "Ngày trả phải sau ngày nhận");
            }
        }

        if (result.hasErrors()) {
            return "borrow-form"; // Trả về form kèm lỗi (VAL-05)
        }

        // Thành công - Dùng Flash Attributes (Bonus 2)
        ra.addFlashAttribute("message", "Đăng ký thành công thiết bị!");
        return "redirect:/index";
    }
}
