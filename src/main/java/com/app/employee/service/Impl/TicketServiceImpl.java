//package com.app.employee.service.Impl;
//
//import com.app.employee.Enums.TicketStatus;
//import com.app.employee.dto.TicketCreateDto;
//import com.app.employee.model.Employee;
//import com.app.employee.model.SupportTicket;
//import com.app.employee.repository.EmployeeRepository;
//import com.app.employee.repository.TicketRepository;
//import com.app.employee.service.TicketService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//public class TicketServiceImpl implements TicketService {
//
//    @Autowired
//    private TicketRepository ticketRepository;
//
//    @Autowired
//    private EmployeeRepository employeeRepository;
//
//    @Override
//    public SupportTicket raiseTicket(TicketCreateDto dto) {
//        SupportTicket ticket = new SupportTicket();
//        ticket.setSubject(dto.getSubject());
//        ticket.setDescription(dto.getDescription());
//        ticket.setPriority(dto.getPriority());
//        ticket.setStatus(TicketStatus.OPEN);
//        ticket.setCreatedAt(LocalDateTime.now());
//
//        Employee employee = employeeRepository.findAll().get(0);
//        ticket.setCreatedByEmployee(employee);
//
//        return ticketRepository.save(ticket);
//    }
//
//    @Override
//    public List<SupportTicket> getMyTickets() {
//        return ticketRepository.findAll();
//    }
//
//    @Override
//    public List<SupportTicket> getAllTickets() {
//        return ticketRepository.findAll();
//    }
//
//    @Override
//    public SupportTicket updateTicket(Long id, TicketCreateDto dto) {
//        SupportTicket ticket = ticketRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Ticket not found"));
//        ticket.setSubject(dto.getSubject());
//        ticket.setDescription(dto.getDescription());
//        ticket.setPriority(dto.getPriority());
//        ticket.setUpdatedAt(LocalDateTime.now());
//
//        return ticketRepository.save(ticket);
//    }
//
//    @Override
//    public SupportTicket assignTicket(Long id, Long employeeId) {
//        SupportTicket ticket = ticketRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Ticket not found"));
//        Employee employee = employeeRepository.findById(employeeId)
//                .orElseThrow(() -> new RuntimeException("Employee not found"));
//        ticket.setAssignedToEmployee(employee);
//        ticket.setStatus(TicketStatus.IN_PROGRESS);
//        ticket.setUpdatedAt(LocalDateTime.now());
//
//        return ticketRepository.save(ticket);
//    }
//
//    @Override
//    public SupportTicket closeTicket(Long id) {
//        SupportTicket ticket = ticketRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Ticket not found"));
//        ticket.setStatus(TicketStatus.CLOSED);
//        ticket.setUpdatedAt(LocalDateTime.now());
//
//        return ticketRepository.save(ticket);
//    }
//}
