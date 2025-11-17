package com.example.demo.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.example.demo.CitizenPlan;
import com.example.demo.repo.CitizenPlanRepository;
import com.example.demo.request.SearchRequest;
import com.example.demo.util.EmailUtils;
import com.example.demo.util.ExcelGenerator;
import com.example.demo.util.PDFGenerator;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
@Service
public class ReportServiceImpl implements ReportService {

	@Autowired
	private CitizenPlanRepository planRepo;
	
	@Autowired
	private ExcelGenerator excelGenerator;
	
	@Autowired
	private PDFGenerator pDFGenerator;
	
	@Autowired
	private EmailUtils emailUtils;
	
	@Override
	public List<String> getPlanNames() {
		// TODO Auto-generated method stub
		return  planRepo.getPlanNames();
	}

	@Override
	public List<String> getPlanStatuses() {
		// TODO Auto-generated method stub
		return planRepo.getPlanStatus();
	}

	@Override
	public List<CitizenPlan> search(SearchRequest request) {
	
		// TODO Auto-generated method stub
	    CitizenPlan entity=new CitizenPlan();
//	    BeanUtils.copyProperties(request, entity); //it is initializing to empty values hence this is searching for empty values 
	    if(null!=request.getPlanName() && !"".equals(request.getPlanName()))
	    {
	    	entity.setPlanName(request.getPlanName());
	    }
	    if(null!=request.getPlanStatus() && !"".equals(request.getPlanStatus()))
	    {
	    	entity.setPlanStatus(request.getPlanStatus());
	    }
	    if(null!=request.getGender() && !"".equals(request.getGender()))
	    {
	    	entity.setGender(request.getGender());
	    }
	    if (request.getStartDate() != null && !request.getStartDate().isEmpty()) {
	        LocalDate startDate = LocalDate.parse(request.getStartDate()); // Default ISO yyyy-MM-dd
	        entity.setPlanStartDate(startDate);
	    }
	    if (request.getEndDate() != null && !request.getEndDate().isEmpty()) {
	        LocalDate startDate = LocalDate.parse(request.getEndDate()); // Default ISO yyyy-MM-dd
	        entity.setPlanEndDate(startDate);
	    }

		return planRepo.findAll(Example.of(entity));
	}

	@Override
	public boolean exportExcel(HttpServletResponse response) throws Exception{
		// TODO Auto-generated method stub
		File f=new File("plans.xls");
		excelGenerator.generate(response,f);
		
		String subject="Test mail subject";
		String body="<h1>Test Mail body</h1>";
		String to="kambamsindhu2001@gmail.com";
		
		
		emailUtils.sendEmail(subject, body, to,f);
		f.delete();
		        return true;     
	}

	@Override
	public boolean exportPdf(HttpServletResponse response) throws Exception{
		File f=new File("Plans.pdf");

		pDFGenerator.generate(response,f);

		String subject="Test mail subject";
		String body="<h1>Test Mail body</h1>";
		String to="kambamsindhu2001@gmail.com";
		
		
		emailUtils.sendEmail(subject, body, to,f);
		f.delete();
		        return true;   
	}

}
