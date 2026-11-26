package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Entity.Ticket;
import Service.FanService;
import Service.TicketService;
import org.springframework.web.bind.annotation.RequestBody;
@RestController
@RequestMapping("tickets")
public class TicketController {

	@Autowired
	TicketService ticketSer;
	
	@Autowired
	FanService fanSer;
	
	@PostMapping("{fanId}")
	public String newTicket(@PathVariable Long fanId, @RequestBody Ticket t) {
	   ticketSer.newTicket(fanId, t);
	   return "ticket added!";
	}
	
	@DeleteMapping("{id}")
	public String deleteTicket(@PathVariable Long id) {
		ticketSer.deleteTicket(id);
		return "ticket deleted!";
	}
	
}
