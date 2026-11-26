package Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Entity.Fan;
import Entity.Ticket;
import Repository.FanRepository;
import Repository.TicketRepository;

@Service
public class FanService {
	@Autowired
	FanRepository fanRep;
	
	@Autowired
	TicketRepository ticketRep;
	
	public Optional<Fan> getFan(Long id){
		return fanRep.findById(id);
	}
	
	public String newFan(Fan f) {
		fanRep.save(f);
		return "new fan saved!";
	}
	
	public String deleteFan(Long id) {
		Fan f = fanRep.findById(id).get();
		
		List<Ticket> tickets = f.getTickets(); //tekrar bakılacak
		
		 for (Ticket t : tickets) {
		        t.setFan(null);
		        ticketRep.save(t);
		    }

		    fanRep.delete(f);

		    return "Fan deleted!";
		
	}
	
	
	
	

}
