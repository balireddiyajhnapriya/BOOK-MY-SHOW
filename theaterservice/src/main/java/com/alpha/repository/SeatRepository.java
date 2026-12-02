package com.alpha.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.entity.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {

	List<Seat> findByShowId(long showid);
	    List<Seat> findByShow_IdAndSeatnoIn(long showid, List<String> seatnos);
		List<Seat> findByShow_IdAndStatusIgnoreCase(long showId, String string);
		Optional<Seat> findByShow_IdAndSeatno(long showId, String seatNo);
	}
