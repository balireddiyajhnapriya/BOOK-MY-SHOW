package com.alpha.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class CreateShowDto {

    private String title;
    private long movieid;
    private String description;
    private LocalDate date;
    private LocalTime starttime;
    private String languages;
    private double duration;
    private int screenno;
    private int seatcapacity;
    
	public int getSeatcapacity() {
		return seatcapacity;
	}
	public void setSeatcapacity(int seatcapacity) {
		this.seatcapacity = seatcapacity;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public long getMovieid() {
		return movieid;
	}
	public void setMovieid(long movieid) {
		this.movieid = movieid;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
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
	public String getLanguages() {
		return languages;
	}
	public void setLanguages(String languages) {
		this.languages = languages;
	}
	public double getDuration() {
		return duration;
	}
	public void setDuration(double duration) {
		this.duration = duration;
	}
	public int getScreenno() {
		return screenno;
	}
	public void setScreenno(int screenno) {
		this.screenno = screenno;
	}

    // Generate getters and setters
}
