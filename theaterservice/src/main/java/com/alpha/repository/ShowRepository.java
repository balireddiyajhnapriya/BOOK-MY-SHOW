package com.alpha.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.entity.Show;
import com.alpha.entity.Theater;

public interface ShowRepository extends JpaRepository<Show, Long> {

    Optional<Show> findByDateAndStarttimeAndScreennoAndTheater(
            LocalDate date,
            LocalTime starttime,
            int screenno,
            Theater theater);
    boolean existsByDateAndStarttimeAndScreennoAndTheaterAndIdNot(
            LocalDate date,
            LocalTime starttime,
            int screenno,
            Theater theater,
            long id);
    

        List<Show> findByTheater_IdAndDate(long theaterid, LocalDate date);

        List<Show> findByTheater_IdAndMovie_TitleContainingIgnoreCase(
                long theaterid, String movie);

        List<Show> findByTheater_IdAndScreenno(long theaterid, int screenno);
		List<Show> findByTheater_Id(long theaterid);
    
}