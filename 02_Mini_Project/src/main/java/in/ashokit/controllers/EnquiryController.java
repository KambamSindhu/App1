package in.ashokit.controllers;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokit.binding.DashboardResponse;
import in.ashokit.binding.EnquiryForm;
import in.ashokit.binding.EnquirySearchCriteria;
import in.ashokit.entity.StudentEnqEntity;
import in.ashokit.service.EnquiryService;
import java.util.List;
@Controller
public class EnquiryController {
    
	@Autowired
	HttpSession session;
	
	@Autowired
	EnquiryService enquiryService;
	@GetMapping("/dashboard")
	public String dashboardPage(Model model) {
		 Integer userId = (Integer) session.getAttribute("userId");
	    DashboardResponse dashboard = enquiryService.getDashbpardData(userId);
	    model.addAttribute("dashboard", dashboard);
       
	    return "dashboard";
	}
	
	@GetMapping("/enquiry")
	public String addEnquiryPage(Model model) {
		
		List<String> courses = enquiryService.getCourseName();
        List<String> statuses = enquiryService.getEnqStatus();

        model.addAttribute("courses", courses);
        model.addAttribute("statuses", statuses);

		return "addEnquiry";
	}
	
	@PostMapping("/enquiry")
	public String handleAddEnquires(@ModelAttribute("enquiryForm") EnquiryForm form,Model model)
	{
		System.out.print(form);
		boolean status=enquiryService.upsertEnquiry(form);
		if(status)
		{
			model.addAttribute("succMsg","Enquiry added successfully");
		}
		else {
			model.addAttribute("errMsg","please check the details");
		}
		  return addEnquiryPage(model);
	}
	
	
	@GetMapping("/logout")
	public String logout()
	{
		session.invalidate();
		return "index";
	}
	
	public void intiForm(Model model)
	{
		
		List<String> courses = enquiryService.getCourseName();
        List<String> statuses = enquiryService.getEnqStatus();
        
        EnquiryForm formObj=new EnquiryForm();
        model.addAttribute("courses", courses);
        model.addAttribute("statuses", statuses);
        model.addAttribute("formObj",formObj);
	}
	@GetMapping("/edit/{enqId}")
	public String editEnquiry(@PathVariable Integer enqId, Model model) {

	    // Get the enquiry data by ID
	    EnquiryForm form = enquiryService.getEnquiry(enqId);

	    // Add form data to model (to pre-fill fields)
	    model.addAttribute("editenquiryForm", form); 

	    // Add dropdown data
	    model.addAttribute("courses", enquiryService.getCourseName());
	    model.addAttribute("statuses", enquiryService.getEnqStatus());

	    // Reuse the same addEnquiry page
	    return "edit";
	}
	
	@PostMapping("/editenquiry")
    public String handleEditEnquiry(@ModelAttribute("editenquiryForm") EnquiryForm form, Model model) {

        boolean status = enquiryService.upsertEnquiry(form);

        if (status) {
            model.addAttribute("succMsg", "Enquiry updated successfully!");
        } else {
            model.addAttribute("errMsg", "Failed to update enquiry. Try again.");
        }

        // reload updated data
        model.addAttribute("editenquiryForm", form);
        model.addAttribute("courses", enquiryService.getCourseName());
        model.addAttribute("statuses", enquiryService.getEnqStatus());

        return "edit";
    }
	@GetMapping("/enquires")
	public String viewEnquiryPage(Model model) {

		intiForm(model);
	    Integer userId = (Integer) session.getAttribute("userId");
	    List<StudentEnqEntity> enquiries = enquiryService.getEnquires(userId, null);

	    model.addAttribute("enquiries", enquiries);

	    return "viewEnquiry";
	}
	@GetMapping("/filter-enquires")
	public String getFilteredEnqs(@RequestParam  String cname,@RequestParam String status,@RequestParam String mode,Model model)
	{
		
		EnquirySearchCriteria criteria=new EnquirySearchCriteria();
		criteria.setCourseName(cname);
		criteria.setEnquiryStatus(status);
		criteria.setClassMode(mode);
		
		  Integer userId = (Integer) session.getAttribute("userId");
		  
		  
		  List<StudentEnqEntity> filteredEnq=
             enquiryService.getFilteredEnquires(userId, criteria);
		  
		
		 model.addAttribute("enquiries", filteredEnq);
		    model.addAttribute("courses", enquiryService.getCourseName());
		    model.addAttribute("statuses", enquiryService.getEnqStatus());

		    return "ViewFilteredEnquires";

	}
}
