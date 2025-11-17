package in.ashokit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.entity.Post;

public interface PostRepo extends JpaRepository<Post,Integer> {

	 List<Post> findByUserUserId(Integer userId);


}
