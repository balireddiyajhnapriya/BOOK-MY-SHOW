package com.alpha.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class TheaterBookingResponseDto {

    private long showid;

    private String title;

    private LocalDate date;

    private LocalTime starttime;

    private String language;

    private int screenno;
    private List<ReservedSeatDto> seats;

	public long getShowid() {
		return showid;
	}

	public void setShowid(long showid) {
		this.showid = showid;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public LocalTime getStarttime() {
		return starttime;
	}

	public void setStarttime(LocalTime starttime) {
		this.starttime = starttime;
	}

	public List<ReservedSeatDto> getSeats() {
		return seats;
	}

	public void setSeats(List<ReservedSeatDto> seats) {
		this.seats = seats;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public int getScreenno() {
		return screenno;
	}

	public void setScreenno(int screenno) {
		this.screenno = screenno;
	}

    // Generate getters and setters
}