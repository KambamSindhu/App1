package com.example.demo.util;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.CitizenPlan;
import com.example.demo.repo.CitizenPlanRepository;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

@Component
public class PDFGenerator {
	@Autowired
	private CitizenPlanRepository planRepo;
	
	public void generate(HttpServletResponse response,File f) throws Exception
	{
		  List<CitizenPlan> records = planRepo.findAll();

			// TODO Auto-generated method stub
			 com.itextpdf.text.Document document = new com.itextpdf.text.Document();
			 
			 PdfWriter.getInstance(document,response.getOutputStream());
			 PdfWriter.getInstance(document, new FileOutputStream(f));
			    com.itextpdf.text.pdf.PdfWriter.getInstance(document, response.getOutputStream());

			    document.open();

			    // Title
			   Font titleFont = new Font(FontFamily.HELVETICA, 18, com.itextpdf.text.Font.BOLD);
			    Paragraph title = new Paragraph("Citizen Plan Report", titleFont);
			   document.add(title);

			    // Create table with 6 columns
			    PdfPTable table = new PdfPTable(6);
			    table.setWidthPercentage(100);
			    table.setSpacingBefore(10f);

			    // Add header cells
			    table.addCell("Citizen ID");
			    table.addCell("Citizen Name");
			    table.addCell("Plan Name");
			    table.addCell("Plan Status");
			    table.addCell("Plan Start Date");
			    table.addCell("Plan End Date");

			    // Add data rows
			    for (CitizenPlan plan : records) {
			        table.addCell(String.valueOf(plan.getCitizenId()));
			        table.addCell(plan.getCitizenName());
			        table.addCell(plan.getPlanName());
			        table.addCell(plan.getPlanStatus());
			        table.addCell(plan.getPlanStartDate() != null ? plan.getPlanStartDate().toString() : "");
			        table.addCell(plan.getPlanEndDate() != null ? plan.getPlanEndDate().toString() : "");
			    }

			    // Add table to document
			    document.add(table);
			    document.close();
	}
}
