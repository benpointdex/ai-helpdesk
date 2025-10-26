package com.helpdesk.ai.repository;

import com.helpdesk.ai.model.Ticket;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface TicketRepo extends MongoRepository<Ticket, ObjectId> {




    Optional<Ticket> findByEmail(String email);
}
