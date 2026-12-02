package com.alpha.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Movie {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;
private String title;
private String description;
private String moviecast;
private double duration;
private String languages;


public Movie(String title, String description, String moviecast, double duration, String languages) {
	super();
	this.title = title;
	this.description = description;
	this.moviecast = moviecast;
	this.duration = duration;
	this.languages = languages;
}

public Movie() {
	super();
}

public long getId() {
	return id;
}
public void setId(long id) {
	this.id = id;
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
public String getCast() {
	return moviecast;
}
public void setCast(String cast) {
	this.moviecast = cast;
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

@Override
public String toString() {
	return "Movie [id=" + id + ", title=" + title + ", description=" + description + ", cast=" + moviecast + ", duration="
			+ duration + ", languages=" + languages + "]";
}


}
