package in.ashokit;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import in.ashokit.entity.CourseEntity;
import in.ashokit.entity.EnqStatusEntity;
import in.ashokit.repo.CourseRepo;
import in.ashokit.repo.EnqStatusRepo;

@Component
public class DataLoader  implements ApplicationRunner {
    
	@Autowired
	private CourseRepo courseRepo;
	
	@Autowired
	private EnqStatusRepo enqRepo;
	
	@Override
	public void run(ApplicationArguments args) throws Exception {
		// TODO Auto-generated method stub
		courseRepo.deleteAll();
		enqRepo.deleteAll();
		
		List<CourseEntity> course=new ArrayList<>();
		CourseEntity c1=new CourseEntity();
		c1.setCourseName("Java");
		course.add(c1);
		
		CourseEntity c2=new CourseEntity();
		c2.setCourseName("DevOps");
		course.add(c2);
		
		CourseEntity c3=new CourseEntity();
		c3.setCourseName("GenAI");
		course.add(c3);
		
		courseRepo.saveAll(course);
		
		List<EnqStatusEntity> enquiry=new ArrayList<>();
		EnqStatusEntity e1 = new EnqStatusEntity();
		e1.setStatusName("New");
		enquiry.add(e1);

		EnqStatusEntity e2 = new EnqStatusEntity();
		e2.setStatusName("Enrolled");
		enquiry.add(e2);

		EnqStatusEntity e3 = new EnqStatusEntity();
		e3.setStatusName("Lost");
		enquiry.add(e3);

		
		enqRepo.saveAll(enquiry);
	}
	
}
