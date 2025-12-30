package com.empmang.Empmanaement.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.empmang.Empmanaement.Entity.Employee;
import com.empmang.Empmanaement.Entity.Leavemanage;
import com.empmang.Empmanaement.Service.EMployeeService;



@Controller
public class MyController {
	
	@Autowired
	private EMployeeService service;
	
	@GetMapping("/")
	
	public String viewHome(Model model)
	
	{
		model.addAttribute("employees",service.getAll());
		return "index";
	}
	
	//show form to add employee in database
	 @GetMapping("/add")
	    public String addForm(Model model) {
	        model.addAttribute("emp", new Employee());
	        return "form";
	    }
	
	
	 @PostMapping("/save")
	  public String saveEmployee(@ModelAttribute("emp") Employee employee) {
	        service.save(employee);
	        return "redirect:/";
	    }
	 
	 // Show form for editing
	    @GetMapping("/edit/{id}")
	    public String editForm(@PathVariable Long id, Model model) {
	        Employee emp = service.getByID(id);
	        model.addAttribute("emp", emp);
	        return "form";
	    }

	    // Delete an employee
	    @GetMapping("emp/delete/{id}")
	    public String deleteEmployee(@PathVariable Long id) {
	        service.delete(id);
	        return "redirect:/";
	    }
	
	
}
