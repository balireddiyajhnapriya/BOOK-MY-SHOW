package com.alpha.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.alpha.dto.ConfirmTicketConsent;
import com.alpha.dto.CreateShowDto;
import com.alpha.dto.CreateTheaterDto;
import com.alpha.dto.ResponseStructure;
import com.alpha.dto.ShowOccupancyDto;
import com.alpha.dto.TheaterBookingRequestDto;
import com.alpha.dto.TheaterBookingResponseDto;
import com.alpha.dto.TicketCancellationRequestDto;
import com.alpha.dto.UpdateShowDto;
import com.alpha.dto.UpdateTheaterDto;
import com.alpha.entity.Movie;
import com.alpha.entity.Seat;
import com.alpha.entity.Show;
import com.alpha.entity.Theater;
import com.alpha.service.AdminService;
import com.alpha.service.TheaterService;

@RestController
@RequestMapping("/theater")
public class TheaterController {

    @Autowired
    private TheaterService theaterService;
    @Autowired
    private AdminService adminservice;

    @PostMapping("/createAccount")
    public ResponseEntity<ResponseStructure<Theater>> createAccount(@RequestBody CreateTheaterDto info) {

        return theaterService.createAccount(info);
    }
    @GetMapping("/find")
    public ResponseEntity<ResponseStructure<Theater>> findTheater(
            @RequestParam long id) {

        return theaterService.findTheaterById(id);
    }
    
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseStructure<String>> deleteTheater(
            @RequestParam long id) {

        return theaterService.deleteTheaterById(id);
    }
    @GetMapping("/movie/findall")
    public ResponseEntity<ResponseStructure<List<Movie>>> findallMovies() {
    	return adminservice.findAllMovies();
    }
    @PostMapping("/createNewShow")
    
    public ResponseEntity<ResponseStructure<Show>> createNewShow(
            @RequestParam long theaterid,
            @RequestBody CreateShowDto showdto) {

        return theaterService.createNewShow(theaterid, showdto);
    }
    @GetMapping("/findAllPlayingShows")
    public ResponseEntity<ResponseStructure<List<Show>>> findAllPlayingShows(@RequestParam long theaterid ){
		return theaterService.findAllPlayingShows(theaterid);
    	
    }
    @GetMapping("/Findshow")
    public ResponseEntity<ResponseStructure<Show>> findShow(
            @RequestParam long showid) {

        return theaterService.findShow(showid);
    }
    @PutMapping("/updateShow")
    public ResponseEntity<ResponseStructure<Show>> updateShow(
            @RequestParam long showid,
            @RequestBody UpdateShowDto dto) {

        return theaterService.updateShow(showid, dto);
    }
    @GetMapping("/findMovie")
    public ResponseEntity<ResponseStructure<List<Movie>>> findMovie(
            @RequestParam String moviename) {

        return theaterService.findMovie(moviename);
    }
    @GetMapping("/buytickets")
    public ResponseEntity<ResponseStructure<List<Theater>>> buyTickets(
            @RequestParam String moviename,
            @RequestParam String language,
            @RequestParam LocalDate date) {

        return theaterService.findTheatersByMovieAndLanguageAndDate(
                moviename, language, date);
    }
    @GetMapping("/selectSeats")
    public ResponseEntity<ResponseStructure<List<Seat>>> selectSeats(
            @RequestParam long showid) {
        return theaterService.selectSeats(showid);
    }


    @PatchMapping("/updateAccount")
    public ResponseEntity<ResponseStructure<Theater>> updateTheater(
            @RequestParam long theaterid,
            @RequestBody UpdateTheaterDto dto) {

        return theaterService.updateTheater(theaterid, dto);
    }


    @DeleteMapping("/show/delete")
    public ResponseEntity<ResponseStructure<String>> deleteShow(
            @RequestParam long theaterid,
            @RequestParam long showid) {

        return theaterService.deleteShow(theaterid, showid);
    }


    @GetMapping("/show/findByDate")
    public ResponseEntity<ResponseStructure<List<Show>>> findByDate(
            @RequestParam long theaterid,
            @RequestParam LocalDate date) {

        return theaterService.findByDate(theaterid, date);
    }


    @GetMapping("/show/findByMovie")
    public ResponseEntity<ResponseStructure<List<Show>>> findByMovie(
            @RequestParam long theaterid,
            @RequestParam String movie) {

        return theaterService.findByMovie(theaterid, movie);
    }


    @GetMapping("/show/findByScreen")
    public ResponseEntity<ResponseStructure<List<Show>>> findByScreen(
            @RequestParam long theaterid,
            @RequestParam int screenno) {

        return theaterService.findByScreen(theaterid, screenno);
    }


    @GetMapping("/show/getShowDetails")
    public ResponseEntity<ResponseStructure<Show>> getShowDetails(
			@RequestParam long theaterid,
            @RequestParam long showid) {

        return theaterService.getShowDetails(theaterid, showid);
    }


@PostMapping("/lockSeats")
public ResponseEntity<ResponseStructure<ConfirmTicketConsent>> lockSeats(
        @RequestBody TheaterBookingRequestDto dto) {
    return theaterService.lockSeats(dto);
}

@GetMapping("/confirmticket/{customerId}")
public ResponseEntity<ResponseStructure<ConfirmTicketConsent>>
        getConfirmTicketConsent(
                @PathVariable long customerId) {

    return theaterService.getConfirmTicketConsent(customerId);
}
@PostMapping("/markSeatsBooked/{customerId}")
public ResponseEntity<ResponseStructure<String>> markSeatsBooked(
        @PathVariable long customerId) {

    return theaterService.markSeatsBooked(customerId);
}
@GetMapping("/cancelSeatSelectionTransaction")
public ResponseEntity<?> cancelSeatSelectionTransaction(
        @RequestParam long custid) {

    return theaterService.cancelSeatSelectionTransaction(custid);
}
@PostMapping("/releaseSeats")
public ResponseEntity<ResponseStructure<String>> releaseSeats(
        @RequestBody TicketCancellationRequestDto dto) {

    return theaterService.releaseSeats(dto);
}
@GetMapping("/show/getAllShows")
public ResponseEntity<ResponseStructure<List<Show>>> getAllShows(
        @RequestParam long theaterid) {

    return theaterService.getAllShows(theaterid);
}
//http://localhost:8081/theater/show/updateStatus?showId=3&status=INACTIVE
@PatchMapping("/show/updateStatus")
public ResponseEntity<ResponseStructure<Show>> updateShowStatus(
        @RequestParam long showId,
        @RequestParam String status) {

    return theaterService.updateShowStatus(showId, status);
}
//http://localhost:8081/theater/show/occupancy?showId=3
@GetMapping("/show/occupancy")
public ResponseEntity<ResponseStructure<ShowOccupancyDto>> getShowOccupancy(
        @RequestParam long showId) {

    return theaterService.getShowOccupancy(showId);
}
//http://localhost:8081/theater/show/seatLayout?showId=1
@GetMapping("/show/seatLayout")
public ResponseEntity<ResponseStructure<List<Seat>>> getSeatLayout(
        @RequestParam long showId) {

    return theaterService.getSeatLayout(showId);
}
//http://localhost:8081/theater/show/bookedSeats?showId=1
@GetMapping("/show/bookedSeats")
public ResponseEntity<ResponseStructure<List<Seat>>> getBookedSeats(
        @RequestParam long showId) {

    return theaterService.getBookedSeats(showId);
}
//http://localhost:8081/theater/show/lockedSeats?showId=1
@GetMapping("/show/lockedSeats")
public ResponseEntity<ResponseStructure<List<Seat>>> getLockedSeats(
        @RequestParam long showId) {

    return theaterService.getLockedSeats(showId);
}

@GetMapping("/show/seatStatus")
public ResponseEntity<ResponseStructure<String>> getSeatStatus(
        @RequestParam long showId,
        @RequestParam String seatNo) {

    return theaterService.getSeatStatus(showId, seatNo);
}
}
