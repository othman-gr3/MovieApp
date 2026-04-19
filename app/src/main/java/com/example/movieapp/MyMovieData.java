package com.example.movieapp;

public class MyMovieData {
    private String movieName;
    private String movieDate;
    private Integer movieImage;

    public MyMovieData(String name, String movieDate, Integer movieImage) {
        this.movieName = name;
        this.movieDate = movieDate;
        this.movieImage = movieImage;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getMovieDate() {
        return movieDate;
    }

    public Integer getMovieImage() {
        return movieImage;
    }
}
