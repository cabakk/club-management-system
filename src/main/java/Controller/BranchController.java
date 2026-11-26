package Controller;

import java.util.Optional;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Entity.Branch;
import Service.BranchService;
import Service.ClubService;
import org.springframework.web.bind.annotation.RequestBody;
@RestController
@RequestMapping("branches")
public class BranchController {
	
	@Autowired
	BranchService branchSer;
	
	@Autowired
	ClubService clubSer;
	
	@GetMapping
	public List<Branch> getAll(){
		return branchSer.getBranch();
	}
	
	@GetMapping("{id}")
	public Optional<Branch> getBranch(@PathVariable Long id){
		return branchSer.getBranch(id);
	}
	@PostMapping("{clubId}")
	public String newBranch(@PathVariable Long clubId, @RequestBody Branch b) {
		return branchSer.newBranch(clubId, b);
	}
	
	@GetMapping("club/{clubId}")
	public List<Branch> getBranhces(Long clubId){
		return branchSer.getBranches(clubId);
		
	}
	@DeleteMapping("{id}")
	public String deleteBranch(@PathVariable Long id) {
	    return branchSer.deleteBranch(id);
	}

}
