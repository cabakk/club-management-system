package Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Entity.Club;
import Service.ClubService;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
 @RequestMapping("club")
public class ClubController {
	
	@Autowired
	ClubService clubSer;
	
	@GetMapping
	public List<Club> getAll(){
		return clubSer.getClub();
		}
	@GetMapping("{id}")
	public Optional<Club> getClub(@PathVariable Long id){
		return clubSer.getClub(id);
	}
	
	@PostMapping
	public String save(@RequestBody Club c) {
		return clubSer.saveClub(c);
	}
	
	@DeleteMapping("{id}")
	public String delete(@PathVariable Long id) {
		return clubSer.deleteClub(id);
	}
	
	
	

}
