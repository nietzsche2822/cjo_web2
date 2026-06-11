package com.ifsp.cjo_web2.domain.Address;

import com.ifsp.cjo_web2.domain.event.Event;
import jakarta.persistence.*;

import java.util.UUID;

@Table (name = "address")
@Entity

public class Address {
    @Id
    @GeneratedValue

    private UUID id;
    private String city;
    private String uf;

    @ManyToOne
    @JoinColumn (name = "event_id")

    private Event event;
}
