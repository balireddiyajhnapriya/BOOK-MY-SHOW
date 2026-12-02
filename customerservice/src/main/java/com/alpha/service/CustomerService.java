package com.alpha.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.alpha.dto.BookSeatDto;
import com.alpha.dto.ConfirmTicketConsent;
import com.alpha.dto.CreateCustomerDto;
import com.alpha.dto.MovieDto;
import com.alpha.dto.ReservedSeatDto;
import com.alpha.dto.ResponseStructure;
import com.alpha.dto.SeatDto;
import com.alpha.dto.TheaterBookingRequestDto;
import com.alpha.dto.TheaterBookingResponseDto;
import com.alpha.dto.TheaterDto;
import com.alpha.dto.TicketCancellationRequestDto;
import com.alpha.entity.Customer;
import com.alpha.entity.Ticket;
import com.alpha.exception.CustomerAlreadyExistsException;
import com.alpha.exception.CustomerNotFoundException;
import com.alpha.exception.SeatNotAvailableException;
import com.alpha.exception.TheaterBookingFailedException;
import com.alpha.exception.TicketNotFoundException;
import com.alpha.repository.CustomerRepository;
import com.alpha.repository.TicketRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
 private TicketRepository ticketRepository;
    public ResponseEntity<ResponseStructure<Customer>> createCustomerAccount(
            CreateCustomerDto info) {

        Optional<Customer> customerOptional =
                customerRepository.findByMail(info.getMail());

        if (customerOptional.isPresent()) {
            throw new CustomerAlreadyExistsException(
                    "Customer already exists with this mail");
        }

        Optional<Customer> phoneOptional =
                customerRepository.findByPhone(info.getPhone());

        if (phoneOptional.isPresent()) {
            throw new CustomerAlreadyExistsException(
                    "Customer already exists with this phone number");
        }

        Customer customer = new Customer();

        customer.setName(info.getName());
        customer.setMail(info.getMail());
        customer.setPhone(info.getPhone());
        customer.setAge(info.getAge());
        customer.setGender(info.getGender());

        customer.setTickets(new ArrayList<>());

        Customer savedCustomer = customerRepository.save(customer);

        ResponseStructure<Customer> response =
                new ResponseStructure<>();

        response.setStatuscode(HttpStatus.CREATED.value());
        response.setMessage("CUSTOMER ACCOUNT CREATED SUCCESSFULLY");
        response.setData(savedCustomer);

        return new ResponseEntity<>(
                response, HttpStatus.CREATED);
    }
    
    
    
 

    // DELETE CUSTOMER BY ID
    public ResponseEntity<ResponseStructure<String>> deleteCustomerById(long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer not found with id: " + id));

        customerRepository.delete(customer);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("CUSTOMER DELETED SUCCESSFULLY");
        response.setData("Customer ID: " + id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


	public ResponseEntity<ResponseStructure<Customer>> findCustomerById(long id) {
		  Customer customer = customerRepository.findById(id)
	                .orElseThrow(() -> new CustomerNotFoundException(
	                        "Customer not found with id: " + id));

	        ResponseStructure<Customer> response = new ResponseStructure<>();
	        response.setStatuscode(HttpStatus.OK.value());
	        response.setMessage("CUSTOMER FOUND SUCCESSFULLY");
	        response.setData(customer);

	        return new ResponseEntity<>(response, HttpStatus.OK);
	}
	@Autowired
	private RestTemplate restTemplate;
	
	public MovieDto findMovie(String moviename) {
		String url = "http://localhost:8081/theater/findMovie?moviename="
	            + moviename;
		System.out.println(url);
		MovieDto obj = restTemplate.getForObject(url,MovieDto.class);
		return obj;
	
	}
	public ResponseEntity<ResponseStructure<List<TheaterDto>>> findTheatersByMovieAndLanguageAndDate(
	        String moviename, String language, LocalDate date) {

	    String url = "http://localhost:8081/theater/buytickets"
	            + "?moviename=" + moviename
	            + "&language=" + language
	            + "&date=" + date;

	    System.out.println(url);

	    ResponseEntity<ResponseStructure<List<TheaterDto>>> response =
	            restTemplate.exchange(
	                    url,
	                    HttpMethod.GET,
	                    null,
	                    new ParameterizedTypeReference<ResponseStructure<List<TheaterDto>>>() {}
	            );

	    return response;
	}

public ResponseEntity<ResponseStructure<List<SeatDto>>> selectSeats(long showid) {

    String url = "http://localhost:8081/theater/selectSeats?showid=" + showid;

    System.out.println(url);

    ResponseEntity<ResponseStructure<List<SeatDto>>> response =
            restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<ResponseStructure<List<SeatDto>>>() {}
            );

    return response;
} 
public ResponseEntity<ResponseStructure<ConfirmTicketConsent>> bookSeat(
        BookSeatDto dto) {

    Optional<Customer> customerOptional =
            customerRepository.findById(dto.getCustid());

    if (customerOptional.isEmpty()) {
        throw new CustomerNotFoundException(
                "Customer not found with ID: " + dto.getCustid());
    }

    Customer customer = customerOptional.get();

    TheaterBookingRequestDto request =
            new TheaterBookingRequestDto();

    request.setCustid(dto.getCustid());
    request.setShowid(dto.getShowid());
    request.setSeats(dto.getSeats());
    request.setCustno(String.valueOf(customer.getId()));
    request.setCustomerMobNo(customer.getPhone());

    try {
        return restTemplate.exchange(
                "http://localhost:8081/theater/lockSeats",
                HttpMethod.POST,
                new HttpEntity<>(request),
                new ParameterizedTypeReference<
                        ResponseStructure<ConfirmTicketConsent>>() {});
    } catch (HttpClientErrorException.Conflict e) {
        throw new SeatNotAvailableException(
                "Seat is not available. Please select another seat.");
    }
    catch (RestClientException e) {
        throw new TheaterBookingFailedException(
                "Unable to generate ticket consent: " + e.getMessage());
    }
}
	
	public ResponseEntity<ResponseStructure<Ticket>> payTicket(
	        long customerId) {

	    Optional<Customer> customerOptional =
	            customerRepository.findById(customerId);

	    if (customerOptional.isEmpty()) {
	        throw new CustomerNotFoundException(
	                "Customer not found with ID: " + customerId);
	    }

	    try {
	        ResponseEntity<ResponseStructure<ConfirmTicketConsent>> response =
	                restTemplate.exchange(
	                        "http://localhost:8081/theater/confirmticket/"
	                                + customerId,
	                        HttpMethod.GET,
	                        null,
	                        new ParameterizedTypeReference<
	                                ResponseStructure<ConfirmTicketConsent>>() {}
	                );

	        ConfirmTicketConsent consent =
	                response.getBody().getData();
	        System.out.println("CONSENT DATA: " + consent);
	        System.out.println("Movie: " + consent.getMovieName());
	        System.out.println("Time: " + consent.getTime());
	        System.out.println("Date: " + consent.getDate());
	        System.out.println("Language: " + consent.getLanguage());
	        System.out.println("Theater: " + consent.getTheaterName());
	        System.out.println("Screen: " + consent.getScreenNo());
	        System.out.println("Seats: " + consent.getSeatNoAndCategory());

	        Customer customer = customerOptional.get();

	        // Simulated payment success
	        boolean paymentSuccess = true;

	        if (paymentSuccess) {

	            Ticket ticket = new Ticket();

	            ticket.setUsername(customer.getName());
	            ticket.setSeatno(consent.getSeatNoAndCategory());
	            ticket.setShowtime(consent.getTime());
	            ticket.setMoviename(consent.getMovieName());
	            ticket.setTotalamount(consent.getTotalPrice());
	            ticket.setDate(consent.getDate());
	            ticket.setLanguage(consent.getLanguage());
	            ticket.setBookingdate(LocalDate.now());
	            ticket.setPaymentstatus(true);
	            ticket.setTheatername(consent.getTheaterName());
	            ticket.setScreenno(consent.getScreenNo());
	            ticket.setTicketStatus("BOOKED");
	            ticket.setShowId(consent.getShowId());
	            
	            Ticket savedTicket = ticketRepository.save(ticket);
	            customer.getTickets().add(savedTicket);
	            customerRepository.save(customer);
	           
	         // Update seat status in Theater Service
	         restTemplate.exchange(
	                 "http://localhost:8081/theater/markSeatsBooked/" + customerId,
	                 HttpMethod.POST,
	                 null,
	                 new ParameterizedTypeReference<ResponseStructure<String>>() {}
	         );

	         ResponseStructure<Ticket> result =
	                 new ResponseStructure<>();

	         result.setStatuscode(HttpStatus.OK.value());
	         result.setMessage("PAYMENT SUCCESSFUL. TICKET CONFIRMED");
	         result.setData(savedTicket);

	         return new ResponseEntity<>(result, HttpStatus.OK);
	        }

	    } catch (RestClientException e) {
	        throw new TheaterBookingFailedException(
	                "Unable to retrieve ticket consent: " + e.getMessage());
	    }

	    throw new RuntimeException("Payment failed");
	}
	
	public ResponseEntity<?> cancelSeatSelectionTransaction(long custid) {

	    ResponseEntity<Object> response =
	            restTemplate.exchange(
	                    "http://localhost:8081/theater/cancelSeatSelectionTransaction?custid="
	                            + custid,
	                    HttpMethod.GET,
	                    null,
	                    Object.class
	            );

	    return ResponseEntity.ok(response.getBody());
	}
	
	public ResponseEntity<ResponseStructure<List<Ticket>>> getTicketHistory(
	        long customerId) {

	    Optional<Customer> customerOptional =
	            customerRepository.findById(customerId);

	    if (customerOptional.isEmpty()) {
	        throw new CustomerNotFoundException(
	                "Customer not found with ID: " + customerId);
	    }

	    Customer customer = customerOptional.get();

	    List<Ticket> tickets = customer.getTickets();

	    ResponseStructure<List<Ticket>> response =
	            new ResponseStructure<>();

	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("CUSTOMER TICKET HISTORY FETCHED SUCCESSFULLY");
	    response.setData(tickets);

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<Ticket>> findTicket(long ticketId) {

	    Optional<Ticket> ticketOptional =
	            ticketRepository.findById(ticketId);

	    if (ticketOptional.isEmpty()) {
	        throw new RuntimeException(
	                "Ticket not found with ID: " + ticketId);
	    }

	    ResponseStructure<Ticket> response =
	            new ResponseStructure<>();

	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("TICKET FOUND SUCCESSFULLY");
	    response.setData(ticketOptional.get());

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<List<Ticket>>> getUpcomingBookings(
	        long customerId) {

	    Optional<Customer> customerOptional =
	            customerRepository.findById(customerId);

	    if (customerOptional.isEmpty()) {
	        throw new CustomerNotFoundException(
	                "Customer not found with ID: " + customerId);
	    }

	    List<Ticket> upcomingTickets = new ArrayList<>();

	    for (Ticket ticket : customerOptional.get().getTickets()) {

	        if (!ticket.getDate().isBefore(LocalDate.now())
	                && ticket.isPaymentstatus()) {

	            upcomingTickets.add(ticket);
	        }
	    }

	    ResponseStructure<List<Ticket>> response =
	            new ResponseStructure<>();

	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("UPCOMING BOOKINGS FETCHED SUCCESSFULLY");
	    response.setData(upcomingTickets);

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<Ticket>> getBookingStatus(long ticketId) {

	    Optional<Ticket> ticketOptional = ticketRepository.findById(ticketId);

	    if (ticketOptional.isEmpty()) {
	        throw new RuntimeException("Ticket not found with ID: " + ticketId);
	    }

	    Ticket ticket = ticketOptional.get();

	    ResponseStructure<Ticket> structure = new ResponseStructure<>();
	    structure.setStatuscode(HttpStatus.OK.value());
	    structure.setMessage("BOOKING STATUS FETCHED SUCCESSFULLY");
	    structure.setData(ticket);

	    return new ResponseEntity<>(structure, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<Ticket>> cancelTicket(long ticketId) {

	    Optional<Ticket> ticketOptional =
	            ticketRepository.findById(ticketId);

	    if (ticketOptional.isEmpty()) {
	        throw new RuntimeException(
	                "Ticket not found with ID: " + ticketId);
	    }

	    Ticket ticket = ticketOptional.get();

	    if (!ticket.getTicketStatus().equalsIgnoreCase("BOOKED")) {
	        throw new RuntimeException(
	                "Ticket is already cancelled or not booked");
	    }

	    // Extract seat numbers from ticket
	    List<String> seatNumbers = new ArrayList<>();

	    String[] selectedSeats = ticket.getSeatno().split(",");

	    for (String selectedSeat : selectedSeats) {
	        String seatNumber = selectedSeat.split("-")[0].trim();
	        seatNumbers.add(seatNumber);
	    }

	    // Prepare cancellation request
	    TicketCancellationRequestDto dto = new TicketCancellationRequestDto();

	    dto.setShowId(ticket.getShowId());
	    dto.setSeats(seatNumbers);

	    // Release seats in Theater Service
	    restTemplate.postForEntity(
	            "http://localhost:8081/theater/releaseSeats",
	            dto,
	            String.class
	    );

	    // Update ticket status
	    ticket.setTicketStatus("CANCELLED");

	    Ticket updatedTicket = ticketRepository.save(ticket);

	    ResponseStructure<Ticket> response = new ResponseStructure<>();
	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("TICKET CANCELLED SUCCESSFULLY");
	    response.setData(updatedTicket);

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<Ticket>> getCancellationDetails(
	        long ticketId) {

	    Optional<Ticket> ticketOptional =
	            ticketRepository.findById(ticketId);

	    if (ticketOptional.isEmpty()) {
	        throw new RuntimeException(
	                "Ticket not found with ID: " + ticketId);
	    }

	    Ticket ticket = ticketOptional.get();

	    if (!ticket.getTicketStatus().equalsIgnoreCase("BOOKED")) {
	        throw new RuntimeException(
	                "Ticket is already cancelled. Cancellation is not possible");
	    }

	    ResponseStructure<Ticket> response = new ResponseStructure<>();

	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("CANCELLATION DETAILS FETCHED SUCCESSFULLY");
	    response.setData(ticket);

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
}