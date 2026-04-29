package com.damageinc.trillio.managers;

import com.damageinc.trillio.entities.Book;
import com.damageinc.trillio.entities.Movie;
import com.damageinc.trillio.entities.WebLink;

public class BookmarkManager {
        private static BookmarkManager instance = new BookmarkManager();

        private BookmarkManager() {
        }

        public static BookmarkManager getInstance() {
            return instance;
        }

        public Movie createMovie(long id, String title, String profileUrl, int releaseYear, String[] cast, String[] directors, String genre, double imdbRating){
            Movie movie = new Movie();
            movie.setId(id);
            movie.setTitle(title);
            movie.setProfileUrl(profileUrl);
            movie.setReleaseYear(releaseYear);
            movie.setCast(cast);
            movie.setDirectors(directors);
            movie.setGenre(genre);
            movie.setImdbRating(imdbRating);
            return movie;
        }

        public WebLink createWebLink(long id, String title, String url, String host){
            WebLink webLink = new WebLink();
            webLink.setId(id);
            webLink.setTitle(title);
            webLink.setUrl(url);
            webLink.setHost(host);
            return webLink;
        }

        public Book createBook(long id, int publicationYear, String publisher, String[] authors, String genre, double amazonRating){
            Book book = new Book();
            book.setId(id);
            book.setPublicationYear(publicationYear);
            book.setPublisher(publisher);
            book.setAuthors(authors);
            book.setGenre(genre);
            book.setAmazonRating(amazonRating);
            return book;
        }
}
