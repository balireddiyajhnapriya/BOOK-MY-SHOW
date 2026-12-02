package com.alpha.dto;

import java.util.List;
public class TheaterBookingRequestDto {

    private long showid;

    private List<String> seats;
    private int custid;
    private String custno;
    private long customerMobNo;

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

	public int getCustid() {
		return custid;
	}

	public void setCustid(int custid) {
		this.custid = custid;
	}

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

}