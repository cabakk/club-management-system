package Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Entity.Branch;
import Entity.Club;
import Entity.Fan;
import Repository.BranchRepository;
import Repository.ClubRepository;
import Repository.FanRepository;

@Service
public class BranchService {
	
	@Autowired
	BranchRepository branchRep;
	
	@Autowired
	ClubRepository clubRep;
	
	@Autowired
	FanRepository fanRep;
	
	public List<Branch> getBranch() {
		return branchRep.findAll();
	}
	
	public Optional<Branch> getBranch(Long id){
		return branchRep.findById(id);
	}
	
	public List<Branch> getBranches(Long clubId){
		
		Club c = clubRep.findById(clubId).get();
		
		return c.getBranches();
	}
	
	public String newBranch(Long clubId, Branch b) {
		Club c = clubRep.findById(clubId).get();
		b.setClub(c);
		branchRep.save(b);
		return "New branch added!";
				
	}
	
	
	
	
	public String deleteBranch(Long id) {
		for(Fan f: fanRep.findByBranchesId(id)) {
			f.getBranches().removeIf(b -> b.getId()==id);
			fanRep.save(f);
		}
		branchRep.deleteById(id);
		return "branch deleted!";
		
	}
		
}
