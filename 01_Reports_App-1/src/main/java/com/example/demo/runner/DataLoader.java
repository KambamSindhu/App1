package com.example.demo.runner;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.example.demo.CitizenPlan;
import com.example.demo.repo.CitizenPlanRepository;
@Component
public class DataLoader implements ApplicationRunner {

	@Autowired
	private CitizenPlanRepository repo;
		@Override
	public void run(ApplicationArguments args) throws Exception {
		
			repo.deleteAll();
			
			List<CitizenPlan> plans = new ArrayList<>();

	        // ================== Cash Plans ==================
	        CitizenPlan c1 = new CitizenPlan();
	        c1.setCitizenName("John");
	        c1.setGender("Male");
	        c1.setPlanName("Cash");
	        c1.setPlanStatus("Approved");
	        c1.setPlanStartDate(LocalDate.now());
	        c1.setPlanEndDate(LocalDate.now().plusMonths(6));
	        c1.setBenefitAmt(5000.0);
	        plans.add(c1);

	        CitizenPlan c2 = new CitizenPlan();
	        c2.setCitizenName("Alice");
	        c2.setGender("Female");
	        c2.setPlanName("Cash");
	        c2.setPlanStatus("Denied");
	        c2.setDenialReason("Income above eligibility");
	        plans.add(c2);

	        CitizenPlan c3 = new CitizenPlan();
	        c3.setCitizenName("Bob");
	        c3.setGender("Male");
	        c3.setPlanName("Cash");
	        c3.setPlanStatus("Terminated");
	        c3.setPlanStartDate(LocalDate.now().minusMonths(4));
	        c3.setPlanEndDate(LocalDate.now().plusMonths(6));
	        c3.setBenefitAmt(2500.0);
	        c3.setTerminatedDate(LocalDate.now());
	        c3.setTerminationRsn("Violation of rules");
	        plans.add(c3);

	        // ================== Food Plans ==================
	        CitizenPlan f1 = new CitizenPlan();
	        f1.setCitizenName("David");
	        f1.setGender("Male");
	        f1.setPlanName("Food");
	        f1.setPlanStatus("Approved");
	        f1.setPlanStartDate(LocalDate.now());
	        f1.setPlanEndDate(LocalDate.now().plusMonths(12));
	        f1.setBenefitAmt(3000.0);
	        plans.add(f1);

	        CitizenPlan f2 = new CitizenPlan();
	        f2.setCitizenName("Emma");
	        f2.setGender("Female");
	        f2.setPlanName("Food");
	        f2.setPlanStatus("Denied");
	        f2.setDenialReason("Not eligible");
	        plans.add(f2);

	        CitizenPlan f3 = new CitizenPlan();
	        f3.setCitizenName("Frank");
	        f3.setGender("Male");
	        f3.setPlanName("Food");
	        f3.setPlanStatus("Terminated");
	        f3.setPlanStartDate(LocalDate.now().minusMonths(6));
	        f3.setPlanEndDate(LocalDate.now().plusMonths(6));
	        f3.setBenefitAmt(1500.0);
	        f3.setTerminatedDate(LocalDate.now());
	        f3.setTerminationRsn("Fraudulent claim");
	        plans.add(f3);

	        // ================== Medical Plans ==================
	        CitizenPlan m1 = new CitizenPlan();
	        m1.setCitizenName("Grace");
	        m1.setGender("Female");
	        m1.setPlanName("Medical");
	        m1.setPlanStatus("Approved");
	        m1.setPlanStartDate(LocalDate.now());
	        m1.setPlanEndDate(LocalDate.now().plusYears(1));
	        m1.setBenefitAmt(10000.0);
	        plans.add(m1);

	        CitizenPlan m2 = new CitizenPlan();
	        m2.setCitizenName("Henry");
	        m2.setGender("Male");
	        m2.setPlanName("Medical");
	        m2.setPlanStatus("Denied");
	        m2.setDenialReason("Incomplete documents");
	        plans.add(m2);

	        CitizenPlan m3 = new CitizenPlan();
	        m3.setCitizenName("Ivy");
	        m3.setGender("Female");
	        m3.setPlanName("Medical");
	        m3.setPlanStatus("Terminated");
	        m3.setPlanStartDate(LocalDate.now().minusMonths(3));
	        m3.setPlanEndDate(LocalDate.now().plusMonths(9));
	        m3.setBenefitAmt(5000.0);
	        m3.setTerminatedDate(LocalDate.now());
	        m3.setTerminationRsn("Violation of rules");
	        plans.add(m3);

	        // ================== Employment Plans ==================
	        CitizenPlan e1 = new CitizenPlan();
	        e1.setCitizenName("Jack");
	        e1.setGender("Male");
	        e1.setPlanName("Employment");
	        e1.setPlanStatus("Approved");
	        e1.setPlanStartDate(LocalDate.now());
	        e1.setPlanEndDate(LocalDate.now().plusMonths(24));
	        e1.setBenefitAmt(20000.0);
	        plans.add(e1);

	        CitizenPlan e2 = new CitizenPlan();
	        e2.setCitizenName("Kate");
	        e2.setGender("Female");
	        e2.setPlanName("Employment");
	        e2.setPlanStatus("Denied");
	        e2.setDenialReason("Position not available");
	        plans.add(e2);

	        CitizenPlan e3 = new CitizenPlan();
	        e3.setCitizenName("Leo");
	        e3.setGender("Male");
	        e3.setPlanName("Employment");
	        e3.setPlanStatus("Terminated");
	        e3.setPlanStartDate(LocalDate.now().minusMonths(5));
	        e3.setPlanEndDate(LocalDate.now().plusMonths(19));
	        e3.setBenefitAmt(12000.0);
	        e3.setTerminatedDate(LocalDate.now());
	        e3.setTerminationRsn("Resigned without notice");
	        plans.add(e3);
	       
	        repo.saveAll(plans);
	        
		}
	}
