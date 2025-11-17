package in.ashokit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import in.ashokit.entity.StudentEnqEntity;

public interface StudentEnqRepo extends JpaRepository<StudentEnqEntity ,Integer>{
 
	List<StudentEnqEntity> findByUserUserId(Integer userId);
	
	Integer countByUserUserId(Integer userId);

	    // ✅ Count by user and status
	Integer countByUserUserIdAndEnquiryStatus(Integer userId, String status);
	
}
