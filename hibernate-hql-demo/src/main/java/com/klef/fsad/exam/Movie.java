package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name = "movie")
public class Movie 
{
    @Id
    private int id;

    private String name;
    private String releaseDate;
    private String status;
    private double rating;

    // Getters & Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getReleaseDate() { return releaseDate; }
    public void setReleaseDate(String releaseDate) { this.releaseDate = releaseDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
}