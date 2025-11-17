package in.ashokit.service;

import javax.servlet.http.HttpSession;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.Utility.EmailUtils;
import in.ashokit.Utility.PwdUtils;
import in.ashokit.binding.LoginForm;
import in.ashokit.binding.SignUpForm;
import in.ashokit.binding.UnlockForm;
import in.ashokit.entity.UserDtlsEntity;
import in.ashokit.repo.UserDtlsRepo;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserDtlsRepo userDtlsRepo;
	
	@Autowired
	private EmailUtils emailUtils;
	
	@Autowired
	HttpSession session;
	
	
	
	
	@Override
	public String login(LoginForm form) {
		
		UserDtlsEntity entity=userDtlsRepo.findByEmailAndPwd(form.getEmail(), form.getPwd());
		
		if(entity ==null)
		{
			return "InValid Credentials";
		}
		
		 // if account is locked
	    if (entity.getAccStatus().equals("LOCKED")) {
	        return "Your account is locked. Please unlock first.";
	    }

	    // ✅ Account is valid and unlocked → create session
	    session.setAttribute("userId", entity.getUserId());
	    //session.setAttribute("userName", entity.getUserName());  // optional

	    return "UNLOCKED"; // or "SUCCESS" / redirect as needed
	}

	@Override
	public boolean singup(SignUpForm form) {
		
		//TODO: Checking the duplicate
		UserDtlsEntity user=userDtlsRepo.findByEmail(form.getEmail());
		if(user!=null)
		{
			return false; 
		}
		//TODO: copy data from binding obj to entity obj
		UserDtlsEntity entity=new UserDtlsEntity();
		BeanUtils.copyProperties(form, entity);
		
		// TODO: generate random pwd and set to object
		String tempPwd=PwdUtils.generateRandomPwd();
		entity.setPwd(tempPwd);
		
		//TODO : set account status as LOCKED
		entity.setAccStatus("LOCKED");
		
		//TODO: insert record
		userDtlsRepo.save(entity);
		//TODO : send email to unlock the account
		String to=form.getEmail();
		String subject="Unlock your Account";
		StringBuffer body=new StringBuffer("");
		body.append("<h1>User below Temporary pws to unlock your account </h1>");
		
		body.append(tempPwd);
		body.append("<br/>");
		body.append("<a href=\"http://localhost:8080/unlock?email="+to+"\">click her to unlock</a>");
		emailUtils.sendEmail(to,subject , body.toString());
		return true;
	}

	@Override
	public boolean unlockAccount(UnlockForm form) {
		
		  UserDtlsEntity entity = userDtlsRepo.findByEmail(form.getEmail());
		    
		    if (entity != null && entity.getPwd().equals(form.getTempPwd())) {
		        // Update the password and unlock the account
		        entity.setPwd(form.getNewPwd());
		        entity.setAccStatus("UNLOCKED");
		        userDtlsRepo.save(entity);
		        return true;
		    } else {
		        return false;
		    }
	}

	@Override
	public boolean forgotPwd(String email) {
		 UserDtlsEntity entity = userDtlsRepo.findByEmail(email);
		 if (entity != null ) {
		        // Update the password and unlock the account
			 String to=email;
				String subject="Retrived password";
				String body="Password"+entity.getPwd();
		        
		        emailUtils.sendEmail(to,subject , body);
		        return true;
		    } else {
		        return false;
		    }
		
	}

}
