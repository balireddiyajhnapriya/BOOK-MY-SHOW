package com.alpha.dto;

public class ReservedSeatDto {

    private long seatid;

    private String seatno;

    private String category;

    private String status;

	public long getSeatid() {
		return seatid;
	}

	public void setSeatid(long seatid) {
		this.seatid = seatid;
	}

	public String getSeatno() {
		return seatno;
	}

	public void setSeatno(String seatno) {
		this.seatno = seatno;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

    // Generate getters and setters
}