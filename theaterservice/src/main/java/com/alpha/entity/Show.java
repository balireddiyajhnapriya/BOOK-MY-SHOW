package com.alpha.entity;



import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
@Entity
public class Show {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
 private long id;
@ManyToOne
 private Movie movie;
 private String title;
 private String description;
 private double duration;
 private String languages;
 private int screenno;
 private LocalDate date;
 private LocalTime starttime;
 @ManyToOne
 @JoinColumn
 @JsonIgnore
 private Theater theater;
 @JsonIgnore
 @OneToMany(mappedBy = "show")
 private List<Seat> seat;
 
 private int price;
 private int seatcapacity;
 private String status;

 

 public Show(Movie movie, String title, String description, double duration, String languages, int screenno,
		LocalDate date, LocalTime starttime, Theater theater, List<Seat> seat, int price, int seatcapacity,String status) {
	super();
	this.movie = movie;
	this.title = title;
	this.description = description;
	this.duration = duration;
	this.languages = languages;
	this.screenno = screenno;
	this.date = date;
	this.starttime = starttime;
	this.theater = theater;
	this.seat = seat;
	this.price = price;
	this.seatcapacity = seatcapacity;
	this.status=status;
}
 public String getStatus() {
	    return status;
	}

	public void setStatus(String status) {
	    this.status = status;
	}
 public Show() {
	super();
}

 public List<Seat> getSeat() {
	return seat;
}

 public void setSeat(List<Seat> seat) {
	this.seat = seat;
 }

 public int getPrice() {
	return price;
 }

 public void setPrice(int price) {
	this.price = price;
 }

 public int getSeatcapacity() {
	return seatcapacity;
 }

 public void setSeatcapacity(int seatcapacity) {
	this.seatcapacity = seatcapacity;
 }

 public long getId() {
	return id;
 }
 public void setId(long id) {
	this.id = id;
 }
 public Movie getMovie() {
	return movie;
 }
 public void setMovie(Movie movie) {
	this.movie = movie;
 }
 public String getTitle() {
	return title;
 }
 public void setTitle(String title) {
	this.title = title;
 }
 public String getDescription() {
	return description;
 }
 public void setDescription(String description) {
	this.description = description;
 }
 public double getDuration() {
	return duration;
 }
 public void setDuration(double duration) {
	this.duration = duration;
 }
 public String getLanguages() {
	return languages;
 }
 public void setLanguages(String languages) {
	this.languages = languages;
 }
 public int getScreenno() {
	return screenno;
 }
 public void setScreenno(int screenno) {
	this.screenno = screenno;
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

	public Theater getTheater() {
	    return theater;
	}

	public void setTheater(Theater theater) {
	    this.theater = theater;
	}
 @Override
 public String toString() {
	return "Show [id=" + id + ", movie=" + movie + ", title=" + title + ", description=" + description + ", duration="
			+ duration + ", languages=" + languages + ", screenno=" + screenno + "]";
 }
 
 

}
