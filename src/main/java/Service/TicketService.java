package Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Entity.Fan;
import Entity.Ticket;
import Repository.FanRepository;
import Repository.TicketRepository;

@Service
public class TicketService {

	@Autowired
	TicketRepository ticketRep;
	
	@Autowired
	FanRepository fanRep;
	
	
	public String newTicket(Long fanId, Ticket t) {
		Fan f = fanRep.findById(fanId).get();
		
		t.setFan(f);
		
		ticketRep.save(t);
		
		return "Ticket added!";
				
	}
	
	public String deleteTicket(Long id) {
		ticketRep.deleteById(id);
		return "ticket removed!";
	}
	
	
}
