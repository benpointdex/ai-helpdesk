package com.helpdesk.ai.service;

import com.helpdesk.ai.model.Ticket;
import com.helpdesk.ai.repository.TicketRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service


public class TicketService {


    @Autowired
    private TicketRepo ticketRepo;

    public Ticket createTicket(Ticket tick){
        ticketRepo.save(tick);

        return tick;
    }

    public Ticket getTicketById(ObjectId id){
       return ticketRepo.findById(id).orElse(null);

    }
    public Ticket getTicketByEmail(String email){
        return ticketRepo.findByEmail(email).orElse(null);

    }
    public Ticket updateTicket(Ticket tick) {
    return ticketRepo.save(tick);

    }

    }



