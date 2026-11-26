package Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import Entity.Fan;
import Service.FanService;

@RestController
@RequestMapping("fans")
public class FanController {
	@Autowired
	FanService fanSer;
	
	@GetMapping("{id}")
	public Optional<Fan> getFan(@PathVariable Long id){
		return fanSer.getFan(id);
	}
	
	@PostMapping
	public String newFan(@RequestBody Fan f) {
		return fanSer.newFan(f);
	}
	@DeleteMapping("{id}")
	public String deleteFan(@PathVariable Long id) {
		fanSer.deleteFan(id);
		return "fan deleted!";
	}
	

}
