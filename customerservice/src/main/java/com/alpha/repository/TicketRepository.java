package com.alpha.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long>{

}
