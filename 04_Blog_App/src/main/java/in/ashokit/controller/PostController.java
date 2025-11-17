package in.ashokit.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import in.ashokit.Service.PostService;
import in.ashokit.binding.PostFormSubmit;
import in.ashokit.entity.Post;
import in.ashokit.entity.User;

@Controller
public class PostController {

	@Autowired
	HttpSession session;
	
	@Autowired
	PostService postService;
	
	@GetMapping("/logout")
	public String logout()
	{
		session.invalidate();
		return "redirect:/login";
	}
	
	@GetMapping("/AddPost")
	public String addPost(Model model)
	{
	  model.addAttribute("postForm",new PostFormSubmit());
		return "AddPost";
	}
	
	@PostMapping("/AddPost")
	public String handleAddPost(@ModelAttribute("postForm") PostFormSubmit form ,Model model)
	{
		boolean status = postService.addPost(form);
		if (status) {
            model.addAttribute("succMsg", "Post created successfully!");
            model.addAttribute("postForm", new PostFormSubmit());  // clear form
        } else {
            model.addAttribute("errMsg", "Failed to create post.");
        }
		
		return "AddPost";
	}
	
	@GetMapping("/viewPosts")
	public String viewPosts(Model model)
	{
		  Integer id = (Integer) session.getAttribute("userId");

	        if (id == null) {
	            return "redirect:/login"; // if session expired
	        }

	        List<Post> p = postService.getAllEnquired(id);

	        model.addAttribute("p", p);

		return "viewPosts";
	}
	
	@GetMapping("/edit/{postId}")
	public String editPost(@PathVariable Integer postId,Model model)
	{
		PostFormSubmit form=postService.getPost(postId);
		model.addAttribute("postForm",form);
		return "editPost";
	}
	
	@PostMapping("/edit/{postId}")
	public String updatePost(@PathVariable Integer postId,@ModelAttribute("postForm")PostFormSubmit form,Model model)
	{
		boolean status= postService.addPost(form);
		  if (status) {
	            model.addAttribute("succMsg", "Post updated successfully!");
	        } else {
	            model.addAttribute("errMsg", "Failed to update Post. Try again.");
	        }
		  model.addAttribute("postForm",form);
		return "editPost";
	}
	
	@GetMapping("/delete/{postId}")
	public String deletePost(@PathVariable Integer postId, RedirectAttributes ra) {

	    boolean status = postService.deletePost(postId);

	    if (status) {
	        ra.addFlashAttribute("succMsg", "Post deleted successfully!");
	    } else {
	        ra.addFlashAttribute("errMsg", "Failed to delete post. Try again.");
	    }

	    return "redirect:/viewPosts";
	}
    
	@GetMapping("/")
	public String viewAllPosts(Model model) {
	    List<Post> p = postService.getAllPosts();  // <-- no filtering by user
	    model.addAttribute("p", p);
	    return "index";
	}
	@GetMapping("/post/{postId}")
	public String viewFullPost(@PathVariable Integer postId, Model model) {

	    PostFormSubmit form = postService.getPost(postId);
       
	    if (form == null) {
	        return "redirect:/viewAllPosts";  // If postId is wrong
	    }

	    model.addAttribute("post", form);
	    return "fullPost";
	}


	
}
