package com.alpha.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.dto.CreateTheaterDto;
import com.alpha.entity.Theater;
;

public interface TheaterRepository extends JpaRepository<Theater, Long>{

	Optional<Theater> findBycontactnumber(Long contactnumber);

	List<Theater> findDistinctByAllplayingshows_Movie_TitleContainingIgnoreCaseAndAllplayingshows_LanguagesIgnoreCaseAndAllplayingshows_Date(
			String moviename, String language, LocalDate date);

	Optional<Theater> findById(long theaterid);

}
