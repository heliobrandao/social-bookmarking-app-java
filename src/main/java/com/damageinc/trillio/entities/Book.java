package com.damageinc.trillio.entities;

public class Book extends Bookmark{
    private int publicationYear;
    private String publisher;
    private String[] authors;
    private String genre;
    private double amazonRating;

    public int getPublicationYear() {
        return publicationYear;
    }

    public String getPublisher() {
        return publisher;
    }

    public String[] getAuthors() {
        return authors;
    }

    public String getGenre() {
        return genre;
    }

    public double getAmazonRating() {
        return amazonRating;
    }
}
