package in.ashokit.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.ashokit.binding.DashboardResponse;
import in.ashokit.binding.EnquiryForm;
import in.ashokit.binding.EnquirySearchCriteria;
import in.ashokit.entity.StudentEnqEntity;


public interface EnquiryService {
 
	public List<String> getCourseName();
	
	public List<String> getEnqStatus();
	
	public DashboardResponse getDashbpardData(Integer userId);
	
	public boolean upsertEnquiry(EnquiryForm form);
	
	public List<StudentEnqEntity> getEnquires(Integer userId,EnquirySearchCriteria criteria);
	
	public EnquiryForm getEnquiry(Integer enqId);
	
	public List<StudentEnqEntity> getFilteredEnquires(Integer userId,EnquirySearchCriteria criteria);
	
}
