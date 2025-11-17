package com.example.demo.util;

import java.io.File;
import java.io.FileOutputStream;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
public class EmailUtils {
    
	@Autowired
	private JavaMailSender mailSender;
	
	public boolean sendEmail(String subject,String body,String to,File file)
	{
		try {
			MimeMessage mimeMsg=mailSender.createMimeMessage();
			
			MimeMessageHelper helper=new MimeMessageHelper(mimeMsg,true);
			
			helper.setSubject(subject);
			helper.setText(body,true);
			helper.setTo(to);
		    helper.addAttachment("plans-info", file);
		
			mailSender.send(mimeMsg);
		}catch(Exception e)
		{
			
		}
		return true;
	}
}
