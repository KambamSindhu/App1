
package com.example.demo.util;

import java.io.FileOutputStream;
import java.util.List;
import java.io.File;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.CitizenPlan;
import com.example.demo.repo.CitizenPlanRepository;

@Component
public class ExcelGenerator {

	@Autowired
	private CitizenPlanRepository planRepo;
	
	public void generate(HttpServletResponse response,File file) throws Exception
	{
		// TODO Auto-generated method stub
				 List<CitizenPlan> records = planRepo.findAll();
		           
				 
				 Workbook workbook = new XSSFWorkbook(); // use XSSFWorkbook for .xls
				   
				   // Workbook workbook = new HSSFWorkbook(); // use XSSFWorkbook for .xlsx
				    Sheet sheet = workbook.createSheet("Citizen Plans");
				    Row headerRow=sheet.createRow(0);
				    headerRow.createCell(0).setCellValue("Citizen ID");
				    headerRow.createCell(1).setCellValue("Citizen Name");
				    headerRow.createCell(2).setCellValue("Plan Name");
				    headerRow.createCell(3).setCellValue("Plan Status");
				    headerRow.createCell(4).setCellValue("Plan Start Date");
				    headerRow.createCell(5).setCellValue("Plan End Date");
			 
				    int rowNum = 1;
				    for (CitizenPlan plan : records) {
				        Row row = sheet.createRow(rowNum++);
				        row.createCell(0).setCellValue(plan.getCitizenId());
				        row.createCell(1).setCellValue(plan.getCitizenName());
				        row.createCell(2).setCellValue(plan.getPlanName());
				        row.createCell(3).setCellValue(plan.getPlanStatus());
				        row.createCell(4).setCellValue(plan.getPlanStartDate() != null ? plan.getPlanStartDate().toString() : "");
				        row.createCell(5).setCellValue(plan.getPlanEndDate() != null ? plan.getPlanEndDate().toString() : "");
				    }
					FileOutputStream fos=new FileOutputStream(file);
					workbook.write(fos);
					fos.close();
				    ServletOutputStream outputStream=response.getOutputStream();
				    
				       workbook.write(outputStream);
				        workbook.close();
				//        return true;
				    
	}
}
