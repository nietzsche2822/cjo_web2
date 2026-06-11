package com.ifsp.cjo_web2.repositories;

import com.ifsp.cjo_web2.domain.event.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventRepository extends JpaRepository <Event, UUID> {

}
