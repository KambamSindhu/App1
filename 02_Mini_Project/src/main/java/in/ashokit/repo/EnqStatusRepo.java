package in.ashokit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import in.ashokit.entity.EnqStatusEntity;

public interface EnqStatusRepo extends JpaRepository<EnqStatusEntity ,Integer>{

	 @Query("SELECT e.statusName FROM EnqStatusEntity e")
	 List<String> getAllStatus();
}
