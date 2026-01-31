package com.app.employee.repository;

import com.app.employee.model.SupportTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketRepository extends JpaRepository<SupportTicket,Long> {
}
