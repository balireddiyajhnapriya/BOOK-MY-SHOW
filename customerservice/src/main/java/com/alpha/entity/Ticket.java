package com.alpha.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Ticket {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private  long id;
 private String username;
 private String seatno;
 private LocalTime showtime;
private String moviename;
@Column(name = "screenno")
private int screenno;
 private double totalamount;
 private LocalDate date;
 private String language;
 private LocalDate bookingdate;
private boolean paymentstatus;
private String theatername;
private String ticketStatus;
private long showId;

 
 public Ticket() {
	    super();
	}


 public Ticket(String username, String seatno, LocalTime showtime,
	        String moviename, int screenno, double totalamount,
	        LocalDate date, String language, LocalDate bookingdate,
	        boolean paymentstatus, String theatername,String ticketStatus,long showId) {

	    this.username = username;
	    this.seatno = seatno;
	    this.showtime = showtime;
	    this.moviename = moviename;
	    this.screenno = screenno;
	    this.totalamount = totalamount;
	    this.date = date;
	    this.language = language;
	    this.bookingdate = bookingdate;
	    this.paymentstatus = paymentstatus;
	    this.theatername = theatername;
	    this.ticketStatus= ticketStatus;
	    this.showId = showId;
	}

 @Override
public String toString() {
	return "Ticket [id=" + id + ", username=" + username + ", seatno=" + seatno + ", showtime=" + showtime
			+ ", moviename=" + moviename + ", screeno="  + ", totalamount=" + totalamount + ", date=" + date
			+ ", language=" + language + ", bookingdate=" + bookingdate + ", theater=" +  "]";
}
 public long getShowId() {
	    return showId;
	}

	public void setShowId(long showId) {
	    this.showId = showId;
	}
 public String getTicketStatus() {
	return ticketStatus;
}


 public void setTicketStatus(String ticketStatus) {
	this.ticketStatus = ticketStatus;
 }


 public long getId() {
	return id;
 }
 public void setId(long id) {
	this.id = id;
 }
 public String getUsername() {
	return username;
 }
 public void setUsername(String username) {
	this.username = username;
 }
 public String getSeatno() {
	return seatno;
 }
 public void setSeatno(String seatno) {
	this.seatno = seatno;
 }
 public LocalTime getShowtime() {
	return showtime;
 }
 public void setShowtime(LocalTime showtime) {
	this.showtime = showtime;
 }
 public String getMoviename() {
	return moviename;
 }
 public void setMoviename(String moviename) {
	this.moviename = moviename;
 }
 public int getScreenno() {
	    return screenno;
	}

	public void setScreenno(int screenno) {
	    this.screenno = screenno;
	}
 public double getTotalamount() {
	return totalamount;
 }
 public void setTotalamount(double totalamount) {
	this.totalamount = totalamount;
 }
 public LocalDate getDate() {
	return date;
 }
 public void setDate(LocalDate date) {
	this.date = date;
 }
 public String getLanguage() {
	return language;
 }
 public void setLanguage(String language) {
	this.language = language;
 }
 public LocalDate getBookingdate() {
	return bookingdate;
 }
 public void setBookingdate(LocalDate bookingdate) {
	this.bookingdate = bookingdate;
 }
 public boolean isPaymentstatus() {
	return paymentstatus;
 }
 public void setPaymentstatus(boolean paymentstatus) {
	this.paymentstatus = paymentstatus;
 }
 public String getTheatername() {
	return theatername;
 }
 public void setTheatername(String theatername) {
	this.theatername = theatername;
 }

}
