package in.ashokit.Service;

import java.util.List;

import in.ashokit.binding.PostFormSubmit;
import in.ashokit.entity.Post;

public interface PostService {
       
	public boolean addPost(PostFormSubmit post);
	
	public List<Post> getAllEnquired(Integer id);
	
	public PostFormSubmit getPost(Integer id);
	
	public boolean deletePost(Integer id);
	public List<Post> getAllPosts();
}
