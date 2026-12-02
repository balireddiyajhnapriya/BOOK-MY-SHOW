package com.alpha.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Address {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private  long id;

 private String street;
 private String area;
 private String city;
 private String state;
 private int pincode;
 public Address(String street, String area, String city, String state, int pincode) {
	super();
	this.street = street;
	this.area = area;
	this.city = city;
	this.state = state;
	this.pincode = pincode;
 }
 public Address() {
		super();
	}
 public long getId() {
	return id;
 }
 public void setId(long id) {
	this.id = id;
 }
 public String getStreet() {
	return street;
 }
 public void setStreet(String street) {
	this.street = street;
 }
 public String getArea() {
	return area;
 }
 public void setArea(String area) {
	this.area = area;
 }
 public String getCity() {
	return city;
 }
 public void setCity(String city) {
	this.city = city;
 }
 public String getState() {
	return state;
 }
 public void setState(String state) {
	this.state = state;
 }
 public int getPincode() {
	return pincode;
 }
 public void setPincode(int pincode) {
	this.pincode = pincode;
 }
 @Override
 public String toString() {
	return "Address [id=" + id + ", street=" + street + ", area=" + area + ", city=" + city + ", state=" + state
			+ ", pincode=" + pincode + "]";
 }
 
 
}
