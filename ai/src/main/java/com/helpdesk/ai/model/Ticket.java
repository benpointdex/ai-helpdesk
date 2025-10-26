package com.helpdesk.ai.model;


import com.helpdesk.ai.Priority;
import com.helpdesk.ai.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("ticket")


public class Ticket {

    @Id
    private ObjectId id;


    private String summery;


    private String email;
    private LocalDateTime createdOn;
    private LocalDateTime updatedOn;
    private String description;
    private String category;
    private Priority priority;

    private Status status;

//        i am messing with the project what should i do now pls helppp i am drowning help plss..

}
