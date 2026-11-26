package Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Entity.Fan;

public interface FanRepository extends JpaRepository<Fan, Long> {
	 
	List<Fan> findByBranchesId(Long id);

}
