package in.ashokit.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.binding.PostFormSubmit;
import in.ashokit.entity.Post;
import in.ashokit.entity.User;
import in.ashokit.repo.PostRepo;
import in.ashokit.repo.UserRepo;

@Service
public class PostServiceImpl implements PostService {

	@Autowired
	HttpSession session;
	
	@Autowired 
	UserRepo userRepo;
	
	@Autowired
	PostRepo postrepo;
	@Override
	public boolean addPost(PostFormSubmit post) {
		 Post entity;

		    // If postId exists → update existing post
		    if (post.getPostId() != null) {
		        entity = postrepo.findById(post.getPostId())
		                         .orElse(new Post());
		    } 
		    // If postId is null → create new
		    else {
		        entity = new Post();
		    }

		entity.setTitle(post.getTitle());
		entity.setDescription(post.getDescription());
		entity.setContent(post.getContent());

        Integer userId = (Integer) session.getAttribute("userId");
        if (userId != null) {
	    	User user = userRepo.findById(userId).orElse(null);
	    	entity.setUser(user);
	    }
        postrepo.save(entity);
	    return true;
	}
	@Override
	public List<Post> getAllEnquired(Integer id) {
		
		 return postrepo.findByUserUserId(id);
	}
	@Override
	public PostFormSubmit getPost(Integer id) {
		// TODO Auto-generated method stub
		Optional<Post> post = postrepo.findById(id);
		PostFormSubmit form = new PostFormSubmit();
		if(post.isPresent())
		{
			Post entity=post.get();
			form.setPostId(entity.getPostId());
			form.setContent(entity.getContent());
			form.setTitle(entity.getTitle());
			form.setDescription(entity.getDescription());
			
			return form;
		}
		return null;
	}
	@Override
	public boolean deletePost(Integer id) {
		Optional<Post> post = postrepo.findById(id);
		if(post.isPresent())
		{
			Post entity=post.get();
			postrepo.delete(entity);
			return true;
		}
		return false;
	}
   
	@Override
	public List<Post> getAllPosts() {
	    return postrepo.findAll();
	}
}
