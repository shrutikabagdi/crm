//package com.app.employee.Controller;
//
//import com.app.employee.dto.TicketCreateDto;
//import com.app.employee.model.SupportTicket;
//import com.app.employee.service.TicketService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/tickets")
//public class TicketController {
//
//    @Autowired
//    private TicketService ticketService;
//
//    @PostMapping("/employee")
//    public ResponseEntity<SupportTicket> raiseTicket(@RequestBody TicketCreateDto dto) {
//        return new ResponseEntity<>(ticketService.raiseTicket(dto), HttpStatus.CREATED);
//    }
//
//    @GetMapping("/employee")
//    public ResponseEntity<List<SupportTicket>> getMyTickets() {
//        return ResponseEntity.ok(ticketService.getMyTickets());
//    }
//
//    @GetMapping("/support")
//    public ResponseEntity<List<SupportTicket>> getAllTickets() {
//        return ResponseEntity.ok(ticketService.getAllTickets());
//    }
//
//    @PutMapping("/support/{id}")
//    public ResponseEntity<SupportTicket> updateTicket(@PathVariable Long id, @RequestBody TicketCreateDto dto) {
//        return ResponseEntity.ok(ticketService.updateTicket(id, dto));
//    }
//
//    @PutMapping("/support/{id}/assign")
//    public ResponseEntity<SupportTicket> assignTicket(@PathVariable Long id, @RequestBody Long employeeId) {
//        return ResponseEntity.ok(ticketService.assignTicket(id, employeeId));
//    }
//
//    @PutMapping("/support/{id}/close")
//    public ResponseEntity<SupportTicket> closeTicket(@PathVariable Long id) {
//        return ResponseEntity.ok(ticketService.closeTicket(id));
//    }
//}
//
//
//
//
//
//
//
//
//
//
//
////package com.app.employee.Controller;
////
////import com.app.employee.dto.TicketCreateDto;
////import com.app.employee.model.SupportTicket;
////import com.app.employee.service.TicketService;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.HttpStatus;
////import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.*;
////
////import java.util.List;
////
////@RestController
////@RequestMapping
////public class TicketController {
////    @Autowired
////    private TicketService ticketService;
////
////    @PostMapping("/employee/tickets")
////    public ResponseEntity<SupportTicket> raiseTicket(
////            @RequestBody TicketCreateDto dto) {
////        return new ResponseEntity<>(ticketService.raiseTicket(dto), HttpStatus.CREATED);
////    }
////
////    @GetMapping("/employee/tickets")
////    public ResponseEntity<List<SupportTicket>> getMyTickets() {
////        return ResponseEntity.ok(ticketService.getMyTickets());
////    }
////
////    @GetMapping("/support/tickets")
////    public ResponseEntity<List<SupportTicket>> getAllTickets() {
////        return ResponseEntity.ok(ticketService.getAllTickets());
////    }
////
////    @PutMapping("/support/tickets/{id}")
////    public ResponseEntity<SupportTicket> updateTicket(
////            @PathVariable Long id,
////            @RequestBody TicketCreateDto dto) {
////        return ResponseEntity.ok(ticketService.updateTicket(id,dto));
////    }
////
////    @PutMapping("/support/tickets/{id}/assign")
////    public ResponseEntity<SupportTicket> assignTicket(
////            @PathVariable Long id,
////            @RequestBody TicketCreateDto dto) {
////        return ResponseEntity.ok(ticketService.assignTicket(id, dto.getAssignedEmployeeId()));
////    }
////
////    @PutMapping("/support/tickets/{id}/close")
////    public ResponseEntity<SupportTicket> closeTicket(@PathVariable Long id) {
////        return ResponseEntity.ok(ticketService.closeTicket(id));
////    }
////
////}
