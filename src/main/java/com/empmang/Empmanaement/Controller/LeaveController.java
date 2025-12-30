package com.empmang.Empmanaement.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.empmang.Empmanaement.Entity.Leavemanage;
import com.empmang.Empmanaement.Service.LeaveService;

@Controller
public class LeaveController {

    @Autowired
    private LeaveService lservice;

    // Show list of leaves
    @GetMapping("/leave")
    public String viewLeavePage(Model model) {
        model.addAttribute("leaves", lservice.getAll());
        return "Leavemanage";   // your HTML page name
    }

    // Show Add Leave Form
    @GetMapping("/leave/add")
    public String addLeaveForm(Model model) {
        model.addAttribute("leave", new Leavemanage());
        return "Leaveform";     // your HTML form page
    }

    // Save Leave
    @PostMapping("/leave/save")
    public String saveLeave(@ModelAttribute("leave") Leavemanage leave) {
        leave.setStatus("Pending");
        lservice.save(leave);
        return "redirect:/leave";   // FIXED redirect
    }

    // Edit form
    @GetMapping("/leave/edit/{id}")
    public String editLeave(@PathVariable Long id, Model model) {
        model.addAttribute("leave", lservice.getByID(id));
        return "Leaveform";
    }

    // Delete leave
    @GetMapping("/leave/delete/{id}")
    public String deleteLeave(@PathVariable Long id) {
        lservice.delete(id);
        return "redirect:/leave";  // FIXED redirect
    }
}
