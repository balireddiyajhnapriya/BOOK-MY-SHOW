package com.alpha.service;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.alpha.dto.ConfirmTicketConsent;
import com.alpha.dto.CreateShowDto;
import com.alpha.dto.CreateTheaterDto;
import com.alpha.dto.ReservedSeatDto;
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
import com.alpha.exception.MovieNotFoundException;
import com.alpha.exception.SeatAlreadySelectedException;
import com.alpha.exception.SeatNotAvailableException;
import com.alpha.exception.SeatNotFoundException;
import com.alpha.exception.ShowAlreadyExistsException;
import com.alpha.exception.ShowNotFoundException;
import com.alpha.exception.TheaterAlreadyExistsWithContactException;
import com.alpha.exception.TheaterNotFoundException;
import com.alpha.repository.MovieRepository;
import com.alpha.repository.SeatRepository;
import com.alpha.repository.ShowRepository;
import com.alpha.repository.TheaterRepository;
import tools.jackson.databind.ObjectMapper;
import java.util.Set;
import java.util.Collections;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
@Service
public class TheaterService {

    @Autowired
    private TheaterRepository theaterRepository;
@Autowired
private ShowRepository showrepository;
@Autowired
 private MovieRepository movieRepository;
@Autowired
private SeatRepository seatRepository;
	
	public ResponseEntity<ResponseStructure<Theater>> createAccount(CreateTheaterDto info) {
		Optional<Theater> theaterOptional = theaterRepository.findBycontactnumber(info.getContactnumber());
		if(theaterOptional.isPresent()) {
			throw new TheaterAlreadyExistsWithContactException();
		}
	    Theater theater = new Theater();

	    theater.setName(info.getName());
	    theater.setDescription(info.getDescription());
	    theater.setCity(info.getCity());
	    theater.setContactnumber(info.getContactnumber());
	    theater.setMailid(info.getMailid());
	    theater.setTotalscreens(info.getTotalscreens());
	    theater.setAddress(info.getAddress());
	    theater.setStatus("CLOSED");
	    

	   Theater savedTheater = theaterRepository.save(theater);
	   ResponseStructure<Theater> responsestructure = new ResponseStructure<Theater>();
	   responsestructure.setStatuscode(HttpStatus.CREATED.value());
	   responsestructure.setMessage("NEW THEATER CREATED SUCCESSFULLY");
	   responsestructure.setData(savedTheater);
	   return new ResponseEntity<ResponseStructure<Theater>>(responsestructure,HttpStatus.CREATED);
	}
	
	//find theater by id
	public ResponseEntity<ResponseStructure<Theater>> findTheaterById(long id) {

	    Theater theater = theaterRepository.findById(id)
	            .orElseThrow(() -> new TheaterNotFoundException(
	                    "Theater not found with id: " + id));

	    ResponseStructure<Theater> response = new ResponseStructure<>();
	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("THEATER FOUND SUCCESSFULLY");
	    response.setData(theater);
	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	//delete theater by id
	public ResponseEntity<ResponseStructure<String>> deleteTheaterById(long id) {

	    Theater theater = theaterRepository.findById(id)
	            .orElseThrow(() -> new TheaterNotFoundException(
	                    "Theater not found with id: " + id));

	    theaterRepository.delete(theater);

	    ResponseStructure<String> response = new ResponseStructure<>();
	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("THEATER DELETED SUCCESSFULLY");
	    response.setData("Theater ID: " + id);

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	



    public ResponseEntity<ResponseStructure<Theater>> updateTheater(
            long theaterid, UpdateTheaterDto dto) {

        Optional<Theater> optional =
                theaterRepository.findById(theaterid);

        if (optional.isPresent()) {

            Theater theater = optional.get();

            if (dto.getName() != null)
                theater.setName(dto.getName());

            if (dto.getDescription() != null)
                theater.setDescription(dto.getDescription());

            if (dto.getCity() != null)
                theater.setCity(dto.getCity());

            if (dto.getContactnumber() != null)
                theater.setContactnumber(dto.getContactnumber());

            if (dto.getMailid() != null)
                theater.setMailid(dto.getMailid());

            if (dto.getTotalscreens() != null)
                theater.setTotalscreens(dto.getTotalscreens());

            if (dto.getStatus() != null)
                theater.setStatus(dto.getStatus());

            if (dto.getAddress() != null)
                theater.setAddress(dto.getAddress());

            Theater updatedTheater =
                    theaterRepository.save(theater);

            ResponseStructure<Theater> response =
                    new ResponseStructure<>();

            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("THEATER ACCOUNT UPDATED SUCCESSFULLY");
            response.setData(updatedTheater);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }

        throw new RuntimeException(
                "Theater not found with ID: " + theaterid);
    }


    public ResponseEntity<ResponseStructure<String>> deleteShow(
            long theaterid, long showid) {

        Optional<Theater> theaterOptional =
                theaterRepository.findById(theaterid);

        if (theaterOptional.isEmpty()) {
            throw new RuntimeException(
                    "Theater not found with ID: " + theaterid);
        }

        Optional<Show> showOptional =
                showrepository.findById(showid);

        if (showOptional.isEmpty()
                || showOptional.get().getTheater() == null
                || showOptional.get().getTheater().getId() != theaterid) {

            throw new RuntimeException(
                    "Show not found for this theater with ID: " + showid);
        }

        showrepository.delete(showOptional.get());

        ResponseStructure<String> response =
                new ResponseStructure<>();

        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("SHOW DELETED SUCCESSFULLY");
        response.setData("Deleted show ID: " + showid);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    public ResponseEntity<ResponseStructure<List<Show>>> findByDate(
            long theaterid, LocalDate date) {

        Optional<Theater> theaterOptional =
                theaterRepository.findById(theaterid);

        if (theaterOptional.isEmpty()) {
            throw new RuntimeException(
                    "Theater not found with ID: " + theaterid);
        }

        List<Show> shows =
                showrepository.findByTheater_IdAndDate(theaterid, date);

        if (shows.isEmpty()) {
            throw new RuntimeException(
                    "No shows found for this date");
        }

        ResponseStructure<List<Show>> response =
                new ResponseStructure<>();

        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("SHOWS FOUND FOR THE SELECTED DATE");
        response.setData(shows);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<List<Show>>> findByMovie(long theaterid, String movie) {
        Optional<Theater> theaterOptional =
                theaterRepository.findById(theaterid);

        if (theaterOptional.isEmpty()) {
            throw new RuntimeException(
                    "Theater not found with ID: " + theaterid);
        }
        List<Show> shows =
                showrepository
                .findByTheater_IdAndMovie_TitleContainingIgnoreCase(
                        theaterid, movie);

        if (shows.isEmpty()) {
            throw new RuntimeException(
                    "No shows found for movie: " + movie);
        }
        ResponseStructure<List<Show>> response =
                new ResponseStructure<>();

        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("SHOWS FOUND FOR THE MOVIE");
        response.setData(shows);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    public ResponseEntity<ResponseStructure<List<Show>>> findByScreen(
            long theaterid, int screenno) {

        Optional<Theater> theaterOptional =
                theaterRepository.findById(theaterid);

        if (theaterOptional.isEmpty()) {
            throw new RuntimeException(
                    "Theater not found with ID: " + theaterid);
        }

        List<Show> shows =
                showrepository.findByTheater_IdAndScreenno(
                        theaterid, screenno);

        if (shows.isEmpty()) {
            throw new RuntimeException(
                    "No shows found on screen: " + screenno);
        }

        ResponseStructure<List<Show>> response =
                new ResponseStructure<>();

        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("SHOWS FOUND ON THE SELECTED SCREEN");
        response.setData(shows);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<Show>> getShowDetails(
            long theaterid, long showid) {

        Optional<Theater> theaterOptional =
                theaterRepository.findById(theaterid);

        if (theaterOptional.isEmpty()) {
            throw new RuntimeException(
                    "Theater not found with ID: " + theaterid);
        }

        Optional<Show> showOptional =
                showrepository.findById(showid);

        if (showOptional.isEmpty()
                || showOptional.get().getTheater() == null
                || showOptional.get().getTheater().getId() != theaterid) {

            throw new RuntimeException(
                    "Show not found for this theater");
        }

        ResponseStructure<Show> response =
                new ResponseStructure<>();

        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("SHOW DETAILS FETCHED SUCCESSFULLY");
        response.setData(showOptional.get());

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

@Transactional
public ResponseEntity<ResponseStructure<Show>> createNewShow(
        long theaterid, CreateShowDto showdto) {

    Optional<Theater> theaterOptional =
            theaterRepository.findById(theaterid);

    if (theaterOptional.isPresent()) {
        Theater theater = theaterOptional.get();

        // Check duplicate show
        Optional<Show> showOptional =
                showrepository.findByDateAndStarttimeAndScreennoAndTheater(
                        showdto.getDate(),
                        showdto.getStarttime(),
                        showdto.getScreenno(),
                        theater);

        if (showOptional.isPresent()) {
            throw new ShowAlreadyExistsException(
                    "Show already exists in this screen at this date and time");
        }

        // Find movie
        Optional<Movie> movieOptional =
                movieRepository.findById(showdto.getMovieid());

        if (movieOptional.isPresent()) {

            Movie movie = movieOptional.get();

            // Create Show
            Show sh = new Show();

            sh.setTitle(showdto.getTitle());
            sh.setDescription(showdto.getDescription());
            sh.setLanguages(showdto.getLanguages());
            sh.setStarttime(showdto.getStarttime());
            sh.setDate(showdto.getDate());
            sh.setDuration(showdto.getDuration());
            sh.setScreenno(showdto.getScreenno());
            sh.setStatus("ACTIVE");
            sh.setMovie(movie);
            sh.setTheater(theater);	
            // Seat capacity
            int seatcapacity = showdto.getSeatcapacity();

            if (seatcapacity <= 0) {
                throw new IllegalArgumentException(
                        "Seat capacity must be greater than zero");
            }

            sh.setSeatcapacity(seatcapacity);

            // Generate seats
            List<Seat> seats = new ArrayList<>();
            int silverCapacity = seatcapacity / 3;
            int goldCapacity = seatcapacity / 3;
            int diamondCapacity =
                    seatcapacity - silverCapacity - goldCapacity;

            int[] rowIndex = {0};

            addSeats(seats, sh, "Silver", silverCapacity, rowIndex);

            addSeats(seats, sh, "Gold", goldCapacity, rowIndex);

            addSeats(seats, sh, "Diamond", diamondCapacity, rowIndex);

            sh.setSeat(seats);

            // Save Show and Seats
            theater.getAllplayingshows().add(sh);

            Show savedShow = showrepository.save(sh);

            seatRepository.saveAll(seats);

            theaterRepository.save(theater);

            // Response
            ResponseStructure<Show> response =
                    new ResponseStructure<>();

            response.setStatuscode(HttpStatus.CREATED.value());
            response.setMessage("SHOW CREATED SUCCESSFULLY");
            response.setData(savedShow);

            return new ResponseEntity<>(
                    response, HttpStatus.CREATED);

        } else {

            throw new MovieNotFoundException(
                    "Movie not found with ID: " + showdto.getMovieid());
        }

    } else {

        throw new TheaterNotFoundException(
                "Theater not found with ID: " + theaterid);
    }
}
// Helper method to generate seats category-wise
private void addSeats(List<Seat> seats,Show show,String category,int capacity,int[] rowIndex) {
    for (int i = 0; i < capacity; i++) {
        int currentRow = rowIndex[0] + (i / 10);
        int seatNumber = (i % 10) + 1;
        char row = (char) ('A' + currentRow);
        Seat seat = new Seat(row + "" + seatNumber,category,"Available",show);
        seats.add(seat);
    }
    // Move to the next unused row
    rowIndex[0] += (capacity + 9) / 10;
}
	public ResponseEntity<ResponseStructure<List<Show>>> findAllPlayingShows(long theaterid) {

	    Optional<Theater> theaterOptional = theaterRepository.findById(theaterid);

	    if (theaterOptional.isPresent()) {

	        Theater theater = theaterOptional.get();

	        List<Show> shows = theater.getAllplayingshows();

	        if (shows.isEmpty()) {
	            throw new ShowNotFoundException("No shows are available in this theater");
	        }
	        ResponseStructure<List<Show>> response = new ResponseStructure<>();
	        response.setStatuscode(HttpStatus.OK.value());
	        response.setMessage("SHOWS FETCHED SUCCESSFULLY");
	        response.setData(shows);

	        return new ResponseEntity<>(response, HttpStatus.OK);

	    } else {
	        throw new TheaterNotFoundException("Theater not found with ID: " + theaterid);
	    }
	}

	public ResponseEntity<ResponseStructure<Show>> findShow(long showid) {

	    Optional<Show> showOptional = showrepository.findById(showid);

	    if (showOptional.isPresent()) {

	        Show show = showOptional.get();

	        ResponseStructure<Show> response = new ResponseStructure<>();
	        response.setStatuscode(HttpStatus.OK.value());
	        response.setMessage("SHOW FETCHED SUCCESSFULLY");
	        response.setData(show);

	        return new ResponseEntity<>(response, HttpStatus.OK);

	    } else {
	        throw new ShowNotFoundException("Show not found with ID: " + showid);
	    }
	    
	}
	    @Transactional
	public ResponseEntity<ResponseStructure<Show>> updateShow(long sid, UpdateShowDto dto) {

        Optional<Show> showoptional = showrepository.findById(sid);

        if (showoptional.isPresent()) {

            Show show = showoptional.get();

            boolean exists = showrepository
                    .existsByDateAndStarttimeAndScreennoAndTheaterAndIdNot(
                            dto.getDate(),
                            dto.getTime(),
                            dto.getScreenno(),
                            show.getTheater(),
                            sid);

            if (exists) {
                throw new ShowAlreadyExistsException(
                        "A show already exists on this date, time and screen");
            }

            show.setDate(dto.getDate());
            show.setStarttime(dto.getTime());
            show.setScreenno(dto.getScreenno());

            Show updatedShow = showrepository.save(show);

            ResponseStructure<Show> response = new ResponseStructure<>();
            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("SHOW UPDATED SUCCESSFULLY");
            response.setData(updatedShow);
            

            return new ResponseEntity<>(response, HttpStatus.OK);

        } else {
            throw new ShowNotFoundException(
                    "Show not found with ID: " + sid);
        }
    }
	    public ResponseEntity<ResponseStructure<List<Movie>>> findMovie(String moviename) {

	        List<Movie> movies = movieRepository.findByTitleContainingIgnoreCase(moviename);

	        if (!movies.isEmpty()) {

	            ResponseStructure<List<Movie>> response = new ResponseStructure<>();
	            response.setStatuscode(HttpStatus.OK.value());
	            response.setMessage("MOVIES FOUND SUCCESSFULLY");
	            response.setData(movies);

	            return new ResponseEntity<>(response, HttpStatus.OK);

	        } else {
	            throw new MovieNotFoundException(
	                    "No movie found with title: " + moviename);
	        }
	    }
	    public ResponseEntity<ResponseStructure<List<Theater>>> findTheatersByMovieAndLanguageAndDate(
	            String moviename, String language, LocalDate date) {

	        List<Theater> theaters = theaterRepository
	                .findDistinctByAllplayingshows_Movie_TitleContainingIgnoreCaseAndAllplayingshows_LanguagesIgnoreCaseAndAllplayingshows_Date(
	                        moviename, language, date);

	        if (!theaters.isEmpty()) {

	            ResponseStructure<List<Theater>> response = new ResponseStructure<>();
	            response.setStatuscode(HttpStatus.OK.value());
	            response.setMessage("THEATERS FOUND SUCCESSFULLY");
	            response.setData(theaters);

	            return new ResponseEntity<>(response, HttpStatus.OK);

	        } else {
	            throw new TheaterNotFoundException(
	                    "No theaters found for " + moviename +
	                    " in " + language + " on " + date);
	        }
	    }

@Autowired
private RedisTemplate<String, Object> redisTemplate;

public ResponseEntity<ResponseStructure<List<Seat>>> selectSeats(long showid) {

    Optional<Show> showOptional = showrepository.findById(showid);

    if (showOptional.isPresent()) {

        List<Seat> allSeats = seatRepository.findByShowId(showid);

        List<Seat> availableSeats = new ArrayList<>();

        for (Seat seat : allSeats) {

            if (seat.getStatus().equalsIgnoreCase("Available")) {

                String key = "lockseat:" + showid + ":" + seat.getSeatno();

                Boolean locked = redisTemplate.hasKey(key);

                if (!Boolean.TRUE.equals(locked)) {
                    availableSeats.add(seat);
                }
            }
        }

        if (!availableSeats.isEmpty()) {

            ResponseStructure<List<Seat>> response = new ResponseStructure<>();

            response.setStatuscode(HttpStatus.OK.value());
            response.setMessage("AVAILABLE SEATS FOUND SUCCESSFULLY");
            response.setData(availableSeats);

            return new ResponseEntity<>(response, HttpStatus.OK);

        } else {
            throw new SeatNotFoundException(
                    "No available seats found for this show");
        }

    } else {
        throw new ShowNotFoundException("Show not found with ID: " + showid);
    }
}

private static final DefaultRedisScript<Long> RELEASE_LOCK_SCRIPT =
        new DefaultRedisScript<>(
                "if redis.call('get', KEYS[1]) == ARGV[1] " +
                "then return redis.call('del', KEYS[1]) " +
                "else return 0 end",
                Long.class);

@Autowired
private ObjectMapper objectMapper;
private String convertToJson(ConfirmTicketConsent consent) {
    return objectMapper.writeValueAsString(consent);
}

private ConfirmTicketConsent convertToDto(String json) {
    return objectMapper.readValue(json, ConfirmTicketConsent.class);
}
private static final DefaultRedisScript<Long> LOCK_SEATS_SCRIPT =
new DefaultRedisScript<>( "for i = 1, #KEYS do " + " local owner = redis.call('get', KEYS[i]) " + " if owner and owner ~= ARGV[1] then " +
"   return i " +" end " +"end " + "for i = 1, #KEYS do " +" if redis.call('exists', KEYS[i]) == 0 then " +"   redis.call('set', KEYS[i], ARGV[1], 'EX', ARGV[2]) " +" end " +"end " +
    "return 0",Long.class);
public ResponseEntity<ResponseStructure<ConfirmTicketConsent>> lockSeats(
        TheaterBookingRequestDto dto) {

    Optional<Show> showOptional =
            showrepository.findById(dto.getShowid());

    if (showOptional.isEmpty()) {
        throw new ShowNotFoundException(
                "Show not found with ID: " + dto.getShowid());
    }

    if (dto.getSeats() == null || dto.getSeats().isEmpty()) {
        throw new SeatNotFoundException("Please select seats");
    }
   

    if (new HashSet<>(dto.getSeats()).size() != dto.getSeats().size()) {
        throw new SeatNotFoundException("Duplicate seats selected");
    }

    List<Seat> seats =
            seatRepository.findByShow_IdAndSeatnoIn(
                    dto.getShowid(), dto.getSeats());

    if (seats.size() != dto.getSeats().size()) {
        throw new SeatNotFoundException(
                "One or more seats were not found for this show");
    }

    for (Seat seat : seats) {
        if (!seat.getStatus().equalsIgnoreCase("Available")) {
            throw new SeatNotAvailableException(
                    "Seat " + seat.getSeatno() + " is not available");
        }
        if (!seat.getStatus().equalsIgnoreCase("Available")) {
            throw new SeatNotAvailableException(
                    "Seat " + seat.getSeatno() + " is not available"
            );
        }
    }

    String customerId = String.valueOf(dto.getCustid());

    String bookingKey =
            "booking:" + dto.getShowid() + ":" + customerId;

    String customerMutex =
            "bookingmutex:" + dto.getShowid() + ":" + customerId;

    Boolean mutexAcquired = redisTemplate.opsForValue()
            .setIfAbsent(customerMutex, customerId, Duration.ofSeconds(10));

    if (!Boolean.TRUE.equals(mutexAcquired)) {
        throw new SeatAlreadySelectedException(
                "Your previous seat selection is being processed");
    }

    try {

        // 1. Prepare Redis seat-lock keys
        List<String> seatKeys = new ArrayList<>();

        for (String seatno : dto.getSeats()) {
            seatKeys.add(
                    "lockseat:" + dto.getShowid() + ":" + seatno);
        }

        // 2. Lock selected seats for 2 minutes
        Long result = redisTemplate.execute(
                LOCK_SEATS_SCRIPT,
                seatKeys,
                customerId,
                "120"
        );

        if (result == null || result.longValue() != 0) {
            int index = result == null ? 0 : result.intValue() - 1;

            throw new SeatAlreadySelectedException(
                    "Seat " + dto.getSeats().get(index)
                            + " is already selected");
        }

        // 3. Read existing consent from Redis
        String existingJson =
                (String) redisTemplate.opsForValue().get(bookingKey);

        ConfirmTicketConsent consent;

        if (existingJson != null) {
            consent = objectMapper.readValue(
                    existingJson, ConfirmTicketConsent.class);
        } else {
            consent = new ConfirmTicketConsent();
        }

        // 4. Preserve previously selected seats
        List<String> selectedSeats = new ArrayList<>();

        if (consent.getSeatNoAndCategory() != null
                && !consent.getSeatNoAndCategory().isBlank()) {

            String[] previousSeats =
                    consent.getSeatNoAndCategory().split(",");

            for (String previousSeat : previousSeats) {
                if (!previousSeat.trim().isEmpty()
                        && !selectedSeats.contains(previousSeat.trim())) {
                    selectedSeats.add(previousSeat.trim());
                }
            }
        }

        // 5. Add newly selected seats
        for (Seat seat : seats) {

            String seatDetail =
                    seat.getSeatno() + " - " + seat.getCategory();

            if (!selectedSeats.contains(seatDetail)) {
                selectedSeats.add(seatDetail);
            }
        }

        // 6. Get show details
        Show show = showOptional.get();

        // 7. Set ALL ConfirmTicketConsent fields
        consent.setMovieName(show.getMovie().getTitle());
        consent.setDate(show.getDate());
        consent.setTime(show.getStarttime());
        consent.setLanguage(show.getLanguages());

        consent.setNoOfSeats(selectedSeats.size());

        consent.setSeatNoAndCategory(
                String.join(", ", selectedSeats));

        int ticketPrice = show.getPrice() * selectedSeats.size();
        int convinienceFees = 0;

        consent.setTicketPrice(ticketPrice);
        consent.setConvinienceFees(convinienceFees);
        consent.setTotalPrice(ticketPrice + convinienceFees);

        consent.setTheaterName(show.getTheater().getName());
        consent.setScreenNo(show.getScreenno());

        consent.setCustno(dto.getCustno());
        consent.setCustomerMobNo(dto.getCustomerMobNo());
        consent.setShowId(show.getId());

        // 8. Convert the COMPLETE consent object into JSON
        String updatedJson =
                objectMapper.writeValueAsString(consent);

        // 9. Save the complete consent in Redis
        if (existingJson == null) {

            redisTemplate.opsForValue().set(
                    bookingKey,
                    updatedJson,
                    Duration.ofMinutes(2)
            );

        } else {

            Long remainingTime =
                    redisTemplate.getExpire(
                            bookingKey, TimeUnit.SECONDS);

            if (remainingTime == null || remainingTime <= 0) {
                throw new RuntimeException(
                        "Booking selection has expired");
            }

            redisTemplate.opsForValue().set(
                    bookingKey,
                    updatedJson,
                    Duration.ofSeconds(remainingTime)
            );
        }

        // 10. Return the same consent object
        ResponseStructure<ConfirmTicketConsent> response =
                new ResponseStructure<>();

        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("TICKET CONSENT GENERATED SUCCESSFULLY");
        response.setData(consent);

        return new ResponseEntity<>(response, HttpStatus.OK);

    } catch (SeatAlreadySelectedException e) {

        throw e;

    } catch (Exception e) {

        throw new RuntimeException(
                "Unable to lock seats: " + e.getMessage(), e);

    } finally {

        redisTemplate.delete(customerMutex);
    }
}
public void clearRedisBooking(long showid, long custid) {

    String bookingKey =
            "booking:" + showid + ":" + custid;

    String json =
            (String) redisTemplate.opsForValue().get(bookingKey);

    if (json == null) {
        return;
    }

    ConfirmTicketConsent consent =
            objectMapper.readValue(
                    json, ConfirmTicketConsent.class);

    if (consent.getSeatNoAndCategory() != null) {

        String[] selectedSeats =
                consent.getSeatNoAndCategory().split(",");

        for (String seatDetail : selectedSeats) {

            String[] parts = seatDetail.split("-");

            String seatno = parts[0];

            String key =
                    "lockseat:" + showid + ":" + seatno;

            redisTemplate.execute(
                    RELEASE_LOCK_SCRIPT,
                    List.of(key),
                    String.valueOf(custid)
            );
        }
    }

    redisTemplate.delete(bookingKey);
}
public ConfirmTicketConsent getBookingConsent(
        long showid, long custid) {

    String bookingKey =
            "booking:" + showid + ":" + custid;

    String json =
            (String) redisTemplate.opsForValue().get(bookingKey);

    if (json == null) {
        throw new RuntimeException(
                "Booking selection not found or expired");
    }

    return objectMapper.readValue(
            json, ConfirmTicketConsent.class);
}
public ResponseEntity<ResponseStructure<ConfirmTicketConsent>>
getConfirmTicketConsent(long customerId) {

Set<String> keys =
    redisTemplate.keys("booking:*:" + customerId);

if (keys == null || keys.isEmpty()) {
throw new RuntimeException(
        "No booking found for customer ID: " + customerId);
}

String bookingKey = keys.iterator().next();

String json = (String) redisTemplate.opsForValue()
    .get(bookingKey);

try {
ConfirmTicketConsent consent =
        objectMapper.readValue(
                json, ConfirmTicketConsent.class);

ResponseStructure<ConfirmTicketConsent> response =
        new ResponseStructure<>();

response.setStatuscode(HttpStatus.OK.value());
response.setMessage("TICKET CONSENT FOUND");
response.setData(consent);

return new ResponseEntity<>(response, HttpStatus.OK);

} catch (Exception e) {
throw new RuntimeException(
        "Unable to read ticket consent from Redis", e);
}
}
@Transactional
public ResponseEntity<ResponseStructure<String>> markSeatsBooked(
        long customerId) {

    // 1. Find customer's booking in Redis
    Set<String> bookingKeys =
            redisTemplate.keys("booking:*:" + customerId);

    if (bookingKeys == null || bookingKeys.isEmpty()) {
        throw new RuntimeException(
                "Booking not found for customer ID: " + customerId);
    }

    if (bookingKeys.size() > 1) {
        throw new RuntimeException(
                "Multiple bookings found for customer ID: " + customerId);
    }

    String bookingKey = bookingKeys.iterator().next();

    try {

        // 2. Read consent JSON from Redis
        String json =
                (String) redisTemplate.opsForValue().get(bookingKey);

        if (json == null) {
            throw new RuntimeException("Booking expired");
        }

        ConfirmTicketConsent consent =
                objectMapper.readValue(
                        json, ConfirmTicketConsent.class);

        // 3. Extract show ID from booking:showId:customerId
        String[] keyParts = bookingKey.split(":");
        long showId = Long.parseLong(keyParts[1]);

        // 4. Extract seat numbers from consent
        List<String> seatNumbers = new ArrayList<>();

        String[] selectedSeats =
                consent.getSeatNoAndCategory().split(",");

        for (String seatDetail : selectedSeats) {

            String seatNo =
                    seatDetail.split("-")[0].trim();

            seatNumbers.add(seatNo);
        }

        // 5. Fetch selected seats from database
        List<Seat> seats =
                seatRepository.findByShow_IdAndSeatnoIn(
                        showId, seatNumbers);

        if (seats.size() != seatNumbers.size()) {
            throw new RuntimeException(
                    "One or more selected seats were not found");
        }

        // 6. Change seat status to Booked
        for (Seat seat : seats) {

            if (!seat.getStatus().equalsIgnoreCase("Available")) {
                throw new RuntimeException(
                        "Seat " + seat.getSeatno() + " is not available");
            }

            seat.setStatus("Booked");
        }

        // 7. Save updated seat statuses
        seatRepository.saveAll(seats);

        // 8. Delete booking consent from Redis
        redisTemplate.delete(bookingKey);

        ResponseStructure<String> response =
                new ResponseStructure<>();

        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("SEATS BOOKED SUCCESSFULLY");
        response.setData("Selected seats status changed to Booked");

        return new ResponseEntity<>(
                response, HttpStatus.OK);

    } catch (Exception e) {

        throw new RuntimeException(
                "Unable to update seat status: " + e.getMessage(), e);
    }
}
public ResponseEntity<?> cancelSeatSelectionTransaction(long custid) {

    // 1. Find customer's booking key
    Set<String> bookingKeys =
            redisTemplate.keys("booking:*:" + custid);

    if (bookingKeys == null || bookingKeys.isEmpty()) {
        throw new RuntimeException("No booking found for customer");
    }

    // 2. Get booking key
    String bookingKey = bookingKeys.iterator().next();

    // 3. Extract show ID
    String[] parts = bookingKey.split(":");
    long showid = Long.parseLong(parts[1]);

    // 4. Find all locked seats for this show
    Set<String> lockKeys =
            redisTemplate.keys("lockseat:" + showid + ":*");

    if (lockKeys != null) {

        for (String lockKey : lockKeys) {

            Object customerId =
                    redisTemplate.opsForValue().get(lockKey);

            // 5. Check whether the seat belongs to this customer
            if (String.valueOf(custid).equals(String.valueOf(customerId))) {

                String script =
                        "if redis.call('GET', KEYS[1]) == ARGV[1] " +
                        "then return redis.call('DEL', KEYS[1]) " +
                        "else return 0 end";

                DefaultRedisScript<Long> redisScript =
                        new DefaultRedisScript<>();

                redisScript.setScriptText(script);
                redisScript.setResultType(Long.class);

                redisTemplate.execute(
                        redisScript,
                        Collections.singletonList(lockKey),
                        String.valueOf(custid)
                );
            }
        }
    }

    // 6. Delete booking consent
    redisTemplate.delete(bookingKey);

    // 7. Return updated available seats
    return selectSeats(showid);
}
public ResponseEntity<ResponseStructure<String>> releaseSeats(
        TicketCancellationRequestDto dto) {

    List<Seat> seats = seatRepository.findByShow_IdAndSeatnoIn(
            dto.getShowId(), dto.getSeats());

    if (seats.size() != dto.getSeats().size()) {
        throw new RuntimeException("Some seats were not found");
    }

    for (Seat seat : seats) {

        if (!seat.getStatus().equalsIgnoreCase("Booked")) {
            throw new RuntimeException(
                    "Seat " + seat.getSeatno() + " is not booked");
        }
    }

    for (Seat seat : seats) {
        seat.setStatus("Available");
    }

    seatRepository.saveAll(seats);

    ResponseStructure<String> response = new ResponseStructure<>();
    response.setStatuscode(HttpStatus.OK.value());
    response.setMessage("SEATS RELEASED SUCCESSFULLY");
    response.setData("Selected seats are now Available");

    return new ResponseEntity<>(response, HttpStatus.OK);
}
public ResponseEntity<ResponseStructure<List<Show>>> getAllShows(
        long theaterid) {

    Optional<Theater> theaterOptional =
            theaterRepository.findById(theaterid);

    if (theaterOptional.isEmpty()) {
        throw new RuntimeException(
                "Theater not found with ID: " + theaterid);
    }

    List<Show> shows = showrepository.findByTheater_Id(theaterid);

    ResponseStructure<List<Show>> response =
            new ResponseStructure<>();

    response.setStatuscode(HttpStatus.OK.value());
    response.setMessage("ALL SHOWS FETCHED SUCCESSFULLY");
    response.setData(shows);

    return new ResponseEntity<>(response, HttpStatus.OK);
}
public ResponseEntity<ResponseStructure<Show>> updateShowStatus(
        long showId, String status) {

    Optional<Show> optional = showrepository.findById(showId);

    if (optional.isEmpty()) {
        throw new RuntimeException("Show not found with ID: " + showId);
    }

    if (!status.equalsIgnoreCase("ACTIVE")
            && !status.equalsIgnoreCase("INACTIVE")) {
        throw new RuntimeException("Status must be ACTIVE or INACTIVE");
    }

    Show show = optional.get();

    show.setStatus(status.toUpperCase());

    showrepository.save(show);

    ResponseStructure<Show> response = new ResponseStructure<>();
    response.setStatuscode(HttpStatus.OK.value());
    response.setMessage("SHOW STATUS UPDATED SUCCESSFULLY");
    response.setData(show);

    return new ResponseEntity<>(response, HttpStatus.OK);
}
public ResponseEntity<ResponseStructure<ShowOccupancyDto>> getShowOccupancy(
        long showId) {

    Optional<Show> optional = showrepository.findById(showId);

    if (optional.isEmpty()) {
        throw new RuntimeException("Show not found with ID: " + showId);
    }

    Show show = optional.get();

    int totalSeats = show.getSeatcapacity();
    int bookedSeats = 0;

    for (Seat seat : show.getSeat()) {
        if ("BOOKED".equalsIgnoreCase(seat.getStatus())) {
            bookedSeats++;
        }
    }

    int availableSeats = totalSeats - bookedSeats;

    double percentage = 0;

    if (totalSeats > 0) {
        percentage = (bookedSeats * 100.0) / totalSeats;
    }

    ShowOccupancyDto dto = new ShowOccupancyDto();
    dto.setTotalSeats(totalSeats);
    dto.setBookedSeats(bookedSeats);
    dto.setAvailableSeats(availableSeats);
    dto.setOccupancyPercentage(percentage);

    ResponseStructure<ShowOccupancyDto> response = new ResponseStructure<>();
    response.setStatuscode(HttpStatus.OK.value());
    response.setMessage("SHOW OCCUPANCY FETCHED SUCCESSFULLY");
    response.setData(dto);

    return new ResponseEntity<>(response, HttpStatus.OK);
}
public ResponseEntity<ResponseStructure<List<Seat>>> getSeatLayout(
        long showId) {

    Optional<Show> optional = showrepository.findById(showId);

    if (optional.isEmpty()) {
        throw new RuntimeException("Show not found with ID: " + showId);
    }

    Show show = optional.get();

    ResponseStructure<List<Seat>> response = new ResponseStructure<>();

    response.setStatuscode(HttpStatus.OK.value());
    response.setMessage("SEAT LAYOUT FETCHED SUCCESSFULLY");
    response.setData(show.getSeat());

    return new ResponseEntity<>(response, HttpStatus.OK);
}
public ResponseEntity<ResponseStructure<List<Seat>>> getBookedSeats(
        long showId) {

    Optional<Show> optional = showrepository.findById(showId);

    if (optional.isEmpty()) {
        throw new RuntimeException("Show not found with ID: " + showId);
    }

    List<Seat> bookedSeats =
            seatRepository.findByShow_IdAndStatusIgnoreCase(
                    showId, "Booked");

    ResponseStructure<List<Seat>> response = new ResponseStructure<>();

    response.setStatuscode(HttpStatus.OK.value());
    response.setMessage("BOOKED SEATS FETCHED SUCCESSFULLY");
    response.setData(bookedSeats);

    return new ResponseEntity<>(response, HttpStatus.OK);
}
public ResponseEntity<ResponseStructure<List<Seat>>> getLockedSeats(
        long showId) {

    Optional<Show> optional = showrepository.findById(showId);

    if (optional.isEmpty()) {
        throw new RuntimeException("Show not found with ID: " + showId);
    }

    String keyPattern = "lockseat:" + showId + ":*";

    Set<String> lockedKeys = redisTemplate.keys(keyPattern);

    List<Seat> lockedSeats = new ArrayList<>();

    if (lockedKeys != null && !lockedKeys.isEmpty()) {

        List<String> seatNumbers = new ArrayList<>();

        for (String key : lockedKeys) {

        	String prefix = "lockseat:" + showId + ":";
        	String seatNo = key.substring(prefix.length());

            seatNumbers.add(seatNo);
        }

        lockedSeats = seatRepository.findByShow_IdAndSeatnoIn(
                showId, seatNumbers);
    }

    ResponseStructure<List<Seat>> response = new ResponseStructure<>();

    response.setStatuscode(HttpStatus.OK.value());
    response.setMessage("LOCKED SEATS FETCHED SUCCESSFULLY");
    response.setData(lockedSeats);

    return new ResponseEntity<>(response, HttpStatus.OK);
}
public ResponseEntity<ResponseStructure<String>> getSeatStatus(
        long showId, String seatNo) {

    Optional<Show> optional = showrepository.findById(showId);

    if (optional.isEmpty()) {
        throw new RuntimeException("Show not found with ID: " + showId);
    }

    Optional<Seat> seatOptional =
            seatRepository.findByShow_IdAndSeatno(showId, seatNo);

    if (seatOptional.isEmpty()) {
        throw new RuntimeException("Seat not found: " + seatNo);
    }

    String status = seatOptional.get().getStatus();

    ResponseStructure<String> response = new ResponseStructure<>();

    response.setStatuscode(HttpStatus.OK.value());
    response.setMessage("SEAT STATUS FETCHED SUCCESSFULLY");
    response.setData(status);

    return new ResponseEntity<>(response, HttpStatus.OK);
}
	}

