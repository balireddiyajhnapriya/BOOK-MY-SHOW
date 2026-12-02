package com.alpha.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ConfirmTicketConsent {

    private String movieName;
    private LocalDate date;
    private LocalTime time;
    private String language;
    private int noOfSeats;
    private long showId;
    @JsonProperty("SeatNoAndCategory")
    private String SeatNoAndCategory;

    private int ticketPrice;

    @JsonProperty("ConvinienceFees")
    private int ConvinienceFees;

    @JsonProperty("TheaterName")
    private String TheaterName;

    @JsonProperty("ScreenNo")
    private int ScreenNo;

    @JsonProperty("TotalPrice")
    private int TotalPrice;

    @JsonProperty("Custno")
    private String Custno;

    @JsonProperty("CustomerMobNo")
    private long CustomerMobNo;

    public ConfirmTicketConsent() {
        super();
    }
    

    public ConfirmTicketConsent(String movieName, LocalDate date, LocalTime time, String language, int noOfSeats,
			String seatNoAndCategory, int ticketPrice, int convinienceFees, String theaterName, int screenNo,
			int totalPrice, String custno, long customerMobNo) {
		super();
		this.movieName = movieName;
		this.date = date;
		this.time = time;
		this.language = language;
		this.noOfSeats = noOfSeats;
		SeatNoAndCategory = seatNoAndCategory;
		this.ticketPrice = ticketPrice;
		ConvinienceFees = convinienceFees;
		TheaterName = theaterName;
		ScreenNo = screenNo;
		TotalPrice = totalPrice;
		Custno = custno;
		CustomerMobNo = customerMobNo;
	}


	public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getNoOfSeats() {
        return noOfSeats;
    }

    public void setNoOfSeats(int noOfSeats) {
        this.noOfSeats = noOfSeats;
    }

    public String getSeatNoAndCategory() {
        return SeatNoAndCategory;
    }

    public void setSeatNoAndCategory(String seatNoAndCategory) {
        SeatNoAndCategory = seatNoAndCategory;
    }

    public int getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(int ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public int getConvinienceFees() {
        return ConvinienceFees;
    }

    public void setConvinienceFees(int convinienceFees) {
        ConvinienceFees = convinienceFees;
    }

    public String getTheaterName() {
        return TheaterName;
    }

    public void setTheaterName(String theaterName) {
        TheaterName = theaterName;
    }

    public int getScreenNo() {
        return ScreenNo;
    }

    public void setScreenNo(int screenNo) {
        ScreenNo = screenNo;
    }

    public int getTotalPrice() {
        return TotalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        TotalPrice = totalPrice;
    }

    public String getCustno() {
        return Custno;
    }

    public void setCustno(String custno) {
        Custno = custno;
    }

    public long getCustomerMobNo() {
        return CustomerMobNo;
    }

    public void setCustomerMobNo(long customerMobNo) {
        CustomerMobNo = customerMobNo;
    }
    public long getShowId() {
		return showId;
    }

    public void setShowId(long showId) {
        this.showId = showId;
    }

}