package in.ashokit.service;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;
import javax.transaction.Transactional;

import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.binding.DashboardResponse;
import in.ashokit.binding.EnquiryForm;
import in.ashokit.binding.EnquirySearchCriteria;
import in.ashokit.entity.StudentEnqEntity;
import in.ashokit.entity.UserDtlsEntity;
import in.ashokit.repo.CourseRepo;
import in.ashokit.repo.EnqStatusRepo;
import in.ashokit.repo.StudentEnqRepo;
import in.ashokit.repo.UserDtlsRepo;

@Service
public class EnquiryServiceImpl implements EnquiryService {
 
	@Autowired
	HttpSession session;
	@Autowired
	private CourseRepo courseRepo;
	
	@Autowired
	private EnqStatusRepo enqStatusRepo;
	
	@Autowired
	private UserDtlsRepo userRepo;
	@Autowired
	private StudentEnqRepo studentEnqRepo;
	
	@Override
	public DashboardResponse getDashbpardData(Integer userId) {
		
		 DashboardResponse response = new DashboardResponse();

		    // ✅ Count total
		    Integer total = studentEnqRepo.countByUserUserId(userId);

		    // ✅ Count enrolled
		    Integer enrolled = studentEnqRepo.countByUserUserIdAndEnquiryStatus(userId, "Enrolled");

		    // ✅ Count lost
		    Integer lost = studentEnqRepo.countByUserUserIdAndEnquiryStatus(userId, "Lost");

		    // ✅ Set values in DTO
		    response.setTotalEnquires(total != null ? total : 0);
		    response.setEnrolled(enrolled != null ? enrolled : 0);
		    response.setLost(lost != null ? lost : 0);

		    return response;
	}

	@Override
	public boolean upsertEnquiry(EnquiryForm form) {
		// TODO Auto-generated method stub
		
		StudentEnqEntity entity=new StudentEnqEntity();
		  if (form.getEnquiryId() != null) {
		        Optional<StudentEnqEntity> existing = studentEnqRepo.findById(form.getEnquiryId());
		        if (existing.isPresent()) {
		            entity = existing.get(); // use existing record for update
		        }
		    }
		entity.setStudentName(form.getStudentName());
		entity.setCourseName(form.getCourseName());
		entity.setPhno(form.getPhno());
		entity.setClassMode(form.getClassMode());
		entity.setEnquiryStatus(form.getEnquiryStatus());
		java.sql.Date now = new java.sql.Date(System.currentTimeMillis());
		
		entity.setUpdatedDate(now);
		if (entity.getCreatedDate() == null) {
		    entity.setCreatedDate(now); // only for new records
		} 
		  Integer userId = (Integer) session.getAttribute("userId");
		  System.out.print(userId);
		    if (userId != null) {
		    	UserDtlsEntity user = userRepo.findById(userId).orElse(null);
		    	entity.setUser(user);
		    }

		    studentEnqRepo.save(entity);

		    return true;
	}

	@Override
	public List<StudentEnqEntity> getEnquires(Integer userId, EnquirySearchCriteria criteria) {
		List<StudentEnqEntity> data=studentEnqRepo.findByUserUserId(userId);
		return data;
	}

	@Override
	public List<String> getCourseName() {
		// TODO Auto-generated method stub
		List<String> courses=courseRepo.getAllCourseNames();
		return courses;
	}

	@Override
	public List<String> getEnqStatus() {
		// TODO Auto-generated method stub
		 return enqStatusRepo.getAllStatus();
		
	}

	@Override
	public EnquiryForm getEnquiry(Integer enqId) {
		  Optional<StudentEnqEntity> optional = studentEnqRepo.findById(enqId);
		    if (optional.isPresent()) {
		        StudentEnqEntity entity = optional.get();

		        EnquiryForm form = new EnquiryForm();
		        form.setEnquiryId(entity.getEnquiryId()); // very important

		        form.setStudentName(entity.getStudentName());
		        form.setPhno(entity.getPhno());
		        form.setClassMode(entity.getClassMode());
		        form.setCourseName(entity.getCourseName());
		        form.setEnquiryStatus(entity.getEnquiryStatus());

		        return form;
		    }
		    return null;
		
	}


	@Transactional
	@Override
	public List<StudentEnqEntity> getFilteredEnquires(Integer userId, EnquirySearchCriteria criteria) {
	    Optional<UserDtlsEntity> data = userRepo.findById(userId);
	    if (data.isPresent()) {
	        // safer: fetch enquiries directly from repo
	        List<StudentEnqEntity> enquires = studentEnqRepo.findByUserUserId(userId);
	              

	        if (criteria.getCourseName() != null &&
	            !criteria.getCourseName().isEmpty() &&
	            !"All Courses".equalsIgnoreCase(criteria.getCourseName())) {
	            enquires = enquires.stream()
	                .filter(e -> e.getCourseName().equalsIgnoreCase(criteria.getCourseName()))
	                .collect(Collectors.toList());
	        }

	        if (criteria.getEnquiryStatus() != null &&
	            !criteria.getEnquiryStatus().isEmpty() &&
	            !"All Status".equalsIgnoreCase(criteria.getEnquiryStatus())) {
	            enquires = enquires.stream()
	                .filter(e -> e.getEnquiryStatus().equalsIgnoreCase(criteria.getEnquiryStatus()))
	                .collect(Collectors.toList());
	        }

	        if (criteria.getClassMode() != null &&
	            !criteria.getClassMode().isEmpty() &&
	            !"All Class Modes".equalsIgnoreCase(criteria.getClassMode())) {
	            enquires = enquires.stream()
	                .filter(e -> e.getClassMode().equalsIgnoreCase(criteria.getClassMode()))
	                .collect(Collectors.toList());
	        }

	       

	        return enquires;
	    }

	    return Collections.emptyList();
	}

	
	}
