package Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Entity.Branch;
import Entity.Club;
import Repository.BranchRepository;
import Repository.ClubRepository;

@Service
public class ClubService {
	
	@Autowired
	ClubRepository clubRep;
	
	@Autowired
	BranchRepository branchRep;
	
	
	public List<Club> getClub(){
		return clubRep.findAll();
	}
	
	public Optional<Club> getClub(Long id) {
		return clubRep.findById(id);
	}
	
	public String saveClub(Club c) {
		clubRep.save(c);
		return "New Club Added!";
	}
	
	public String deleteClub(Long id) {
		Club c = clubRep.findById(id).get();
		for(Branch b : c.getBranches()) {
			b.setClub(null);
			branchRep.save(b);
		}

		clubRep.deleteById(id);
	
		return "Club removed!";
	}
	

}
