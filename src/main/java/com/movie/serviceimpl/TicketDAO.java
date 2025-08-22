package com.movie.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie.entity.Ticket;
import com.movie.repo.TicketRepository;
import com.movie.service.TicketService;

@Service
public class TicketDAO implements TicketService{
	
	@Autowired
	private TicketRepository tr;
	
	@Autowired
	private Ticket ticket;
	
	@Override
	public void bookTicket(String movieName, int quantity) {
		ticket.setMovie(movieName);
		ticket.setMembers(quantity);
		Ticket t = tr.save(ticket);
		
		
		
		System.out.println("✅ Ticket Booked Successfully");
		
		System.out.println("Your ticket id is: " + t.getId());
	}
}




