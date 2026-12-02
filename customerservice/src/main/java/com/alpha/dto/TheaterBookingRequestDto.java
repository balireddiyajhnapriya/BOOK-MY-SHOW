package com.alpha.dto;

import java.util.List;

public class TheaterBookingRequestDto {

    private long showid;

    private List<String> seats;
    private long custid;
    private String custno;
    private long customerMobNo;

    
	public String getCustno() {
		return custno;
	}

	public void setCustno(String custno) {
		this.custno = custno;
	}

	public long getCustomerMobNo() {
		return customerMobNo;
	}

	public void setCustomerMobNo(long customerMobNo) {
		this.customerMobNo = customerMobNo;
	}

	public long getShowid() {
		return showid;
	}

	public void setShowid(long showid) {
		this.showid = showid;
	}

	public List<String> getSeats() {
		return seats;
	}

	public void setSeats(List<String> seats) {
		this.seats = seats;
	}

	public long getCustid() {
		return custid;
	}

	public void setCustid(long custid) {
		this.custid = custid;
	}

    // Generate getters and setters
}