package Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long>{

}
