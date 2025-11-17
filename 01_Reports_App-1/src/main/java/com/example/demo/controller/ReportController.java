package com.example.demo.controller;

import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.apache.catalina.filters.ExpiresFilter.XHttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.CitizenPlan;
import com.example.demo.request.SearchRequest;
import com.example.demo.service.ReportService;

@Controller
public class ReportController {
 
	@Autowired
	private ReportService service;
	
	@GetMapping("/pdf")
	public void excelPdf(HttpServletResponse response) throws Exception
	{
		response.setContentType("application/pdf"); //octect-stream is the excel output
		response.addHeader("Content-Disposition", "attachment;file=plans.pdf");
		service.exportPdf(response);
		
	}
	
	@GetMapping("/excel")
	public void excelExport(HttpServletResponse response) throws Exception
	{
		response.setContentType("application/octect-stream"); //octect-stream is the excel output
		response.addHeader("Content-Disposition", "attachment;file=plans.xlsx");
		boolean status=service.exportExcel(response);
		
	}
	
	
	
	@PostMapping("/search")
	public String handleSearch(@ModelAttribute("search") SearchRequest request,Model model)
	{
		System.out.print(request);
		
		List<CitizenPlan> plans=service.search(request);
        model.addAttribute("plans",plans);
		//SearchRequest searchObj=new SearchRequest(); //we dont want to set the object to null 
		//model.addAttribute("search",searchObj); //once the handling of request is completed
		model.addAttribute("names",service.getPlanNames());
		model.addAttribute("status",service.getPlanStatuses());
		return "index";
	}
	
	
	@GetMapping("/")
	public String indexpage(Model model)
	{
		SearchRequest searchObj=new SearchRequest();
		model.addAttribute("search",searchObj);
		model.addAttribute("names",service.getPlanNames());
		model.addAttribute("status",service.getPlanStatuses());
		return "index";
	}
}
