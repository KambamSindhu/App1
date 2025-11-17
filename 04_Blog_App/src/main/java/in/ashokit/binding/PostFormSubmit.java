package in.ashokit.binding;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import in.ashokit.entity.Comment;
import in.ashokit.entity.User;
import lombok.Data;

@Data
public class PostFormSubmit {
	
	private Integer postId;
	private String title;
	private String description;
	
	@Lob
	private String content;
	
	
   
}
