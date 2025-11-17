package in.ashokit.entity;

import java.sql.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name="ALT_STUDENT_DTLS")
@Data
public class StudentEnqEntity {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer enquiryId;
	
	private String studentName;
	
	private Long phno;
	
	private String classMode;
	
	private String courseName;
	
	private String  enquiryStatus;
	
	private Date createdDate;
	
	private Date updatedDate;
	
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId")  // This creates a FK column 'user_id' in ALT_STUDENT_DTLS
    private UserDtlsEntity user;
	
	
}
