package Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Entity.Branch;

public interface BranchRepository extends JpaRepository<Branch, Long>{

}
