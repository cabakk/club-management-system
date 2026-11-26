package Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class Fan {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 Long id;
	 String side;
	 @OneToMany(mappedBy="fan")
	 @JsonIgnoreProperties("fan")

	 List<Ticket> tickets;
	 
	 @ManyToMany
	 @JsonIgnoreProperties("fan")

	 List<Branch> branches;

	 public Long getId() {
		 return id;
	 }

	 public void setId(Long id) {
		 this.id = id;
	 }

	 public String getSide() {
		 return side;
	 }

	 public void setSide(String side) {
		 this.side = side;
	 }

	 public List<Ticket> getTickets() {
		 return tickets;
	 }

	 public void setTickets(List<Ticket> tickets) {
		 this.tickets = tickets;
	 }

	 public List<Branch> getBranches() {
		 return branches;
	 }

	 public void setBranches(List<Branch> branches) {
		 this.branches = branches;
	 }

	
	 
	 

}
