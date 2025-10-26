package com.helpdesk.ai.tools;

import com.helpdesk.ai.model.Ticket;
import com.helpdesk.ai.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor

public class TicketTools {
    @Autowired
    private final TicketService ticketService;

    //crating ticket in the database

    @Tool(description = "This tool helps in creting new ticket in database")
    public Ticket createTicketTool(@ToolParam(description = "Ticket Details") Ticket ticket){

        return ticketService.createTicket(ticket);

    }

    //getting ticket from the db by username

    @Tool(description = "This tool helps getting the ticket from the database by username")

    public Ticket getTicketByEmailTool(@ToolParam(description = "Getting tickets of the user who wants ") String email){
        return ticketService.getTicketByEmail(email);
    }

    @Tool(description = "This tool helps getting the system current daytime.")
    public String getTheTimeTool(){
        return String.valueOf(System.currentTimeMillis());

    }
}
