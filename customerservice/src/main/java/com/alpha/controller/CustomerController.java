package com.alpha.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.alpha.dto.BookSeatDto;
import com.alpha.dto.ConfirmTicketConsent;
import com.alpha.dto.CreateCustomerDto;
import com.alpha.dto.MovieDto;
import com.alpha.dto.ResponseStructure;
import com.alpha.dto.SeatDto;
import com.alpha.dto.TheaterDto;
import com.alpha.entity.Customer;
import com.alpha.entity.Ticket;
import com.alpha.service.CustomerService;

import jakarta.validation.Valid;

@RestController
public class CustomerController {

	@Autowired
	private CustomerService customerService;

	@PostMapping("/customer/createaccount")
	public ResponseEntity<ResponseStructure<Customer>> createCustomerAccount(@RequestBody @Valid CreateCustomerDto info) {

		return customerService.createCustomerAccount(info);
	}

	@GetMapping("/customer/find")
	public ResponseEntity<ResponseStructure<Customer>> findCustomer(@RequestParam long id) {

		return customerService.findCustomerById(id);
	}

	@DeleteMapping("/customer/delete")
	public ResponseEntity<ResponseStructure<String>> deleteCustomer(@RequestParam long id) {

		return customerService.deleteCustomerById(id);
	}

	@GetMapping("/findMovie")
	public MovieDto findMovie(@RequestParam String moviename) {

		return customerService.findMovie(moviename);
	}

	@GetMapping("/buytickets")
	public ResponseEntity<ResponseStructure<List<TheaterDto>>> findTheatersByMovieAndLanguageAndDate(
			@RequestParam String moviename, @RequestParam String language, @RequestParam LocalDate date) {

		return customerService.findTheatersByMovieAndLanguageAndDate(moviename, language, date);
	}

	@GetMapping("/selectSeats")
	public ResponseEntity<ResponseStructure<List<SeatDto>>> selectSeats(@RequestParam long showid) {

		return customerService.selectSeats(showid);
	}

	@PostMapping("/customer/bookSeat")
	public ResponseEntity<ResponseStructure<ConfirmTicketConsent>> bookSeat(@RequestBody BookSeatDto dto) {
		return customerService.bookSeat(dto);
	}

	@PostMapping("/customer/confirmticket/pay")
	public ResponseEntity<ResponseStructure<Ticket>> payTicket(@RequestParam long customerId) {

		return customerService.payTicket(customerId);
	}

	@GetMapping("/cancelSeatSelectionTransaction")
	public ResponseEntity<?> cancelSeatSelectionTransaction(
	        @RequestParam long custid) {

	    return customerService.cancelSeatSelectionTransaction(custid);
	}
	@GetMapping("/customer/ticketpurchase/history")
	public ResponseEntity<ResponseStructure<List<Ticket>>> getTicketHistory(
	        @RequestParam long custid) {

	    return customerService.getTicketHistory(custid);
	}
	@GetMapping("customer/ticketpurchase/find")
	public ResponseEntity<ResponseStructure<Ticket>> findTicket(
	        @RequestParam long tid) {

	    return customerService.findTicket(tid);
	}
	@GetMapping("customer/ticketpurchase/upcoming")
	public ResponseEntity<ResponseStructure<List<Ticket>>> getUpcomingBookings(
	        @RequestParam long custid) {

	    return customerService.getUpcomingBookings(custid);
	}
	@GetMapping("/customer/ticketpurchase/status")
	public ResponseEntity<ResponseStructure<Ticket>> getBookingStatus(
	        @RequestParam long tid) {

	    return customerService.getBookingStatus(tid);
	}
	@DeleteMapping("customer/ticket/cancel")
	public ResponseEntity<ResponseStructure<Ticket>> cancelTicket(
	        @RequestParam long tid) {

	    return customerService.cancelTicket(tid);
	}
	@GetMapping("customer/ticket/cancellation/details")
	public ResponseEntity<ResponseStructure<Ticket>> getCancellationDetails(
	        @RequestParam long tid) {

	    return customerService.getCancellationDetails(tid);
	}
}