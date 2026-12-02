package com.alpha.dto;



public class CreateTheaterDto {

    private String name;
    private String description;
    private String city;
    private long contactnumber;
    private String mailid;
    private int totalscreens;
    private String address;

    public CreateTheaterDto() {
    }

    public CreateTheaterDto(String name, String description, String city,
            long contactnumber, String mailid, int totalscreens,
            String address) {
        this.name = name;
        this.description = description;
        this.city = city;
        this.contactnumber = contactnumber;
        this.mailid = mailid;
        this.totalscreens = totalscreens;
        this.address = address;
    }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public long getContactnumber() {
		return contactnumber;
	}

	public void setContactnumber(long contactnumber) {
		this.contactnumber = contactnumber;
	}

	public String getMailid() {
		return mailid;
	}

	public void setMailid(String mailid) {
		this.mailid = mailid;
	}

	public int getTotalscreens() {
		return totalscreens;
	}

	public void setTotalscreens(int totalscreens) {
		this.totalscreens = totalscreens;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

    // Generate getters and setters using Eclipse
}