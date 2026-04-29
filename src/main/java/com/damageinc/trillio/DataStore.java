package com.damageinc.trillio;

import com.damageinc.trillio.constants.Gender;
import com.damageinc.trillio.constants.MovieGenre;
import com.damageinc.trillio.constants.UserType;
import com.damageinc.trillio.entities.Bookmark;
import com.damageinc.trillio.entities.User;
import com.damageinc.trillio.entities.UserBookmark;
import com.damageinc.trillio.managers.BookmarkManager;
import com.damageinc.trillio.managers.UserManager;

public class DataStore {

    public static final int USER_BOOKMARK_LIMIT = 5;
    public static final int BOOKMARK_COUNT_PER_TYPE = 5;
    public static final int TOTAL_USER_COUNT = 5;
    public static final int BOOKMARK_TYPE_COUNT = 3;

    public static User[] getUsers() {
        return users;
    }

    private static User[] users = new User[TOTAL_USER_COUNT];

    public static Bookmark[][] getBookmarks() {
        return bookmarks;
    }

    private static Bookmark[][] bookmarks = new Bookmark[BOOKMARK_TYPE_COUNT][BOOKMARK_COUNT_PER_TYPE];
    private static UserBookmark[] userBookmarks = new UserBookmark[TOTAL_USER_COUNT * USER_BOOKMARK_LIMIT];

    public static void loadData() {
        loadUsers();
        loadWeblinks();
        loadMovies();
        loadBooks();

    }

    public static void loadUsers() {
        users[0] = UserManager.getInstance().create(1000, "user0@semanticsquare.com","test","John","M", Gender.MALE, UserType.USER);
        users[1] = UserManager.getInstance().create(1001, "user1@semanticsquare.com","test","Sam","M", Gender.MALE, UserType.USER);
        users[2] = UserManager.getInstance().create(1002, "user2@semanticsquare.com", "test", "Anita", "M", Gender.FEMALE, UserType.EDITOR);
        users[3] = UserManager.getInstance().create(1003, "user3@semanticsquare.com", "test", "Sara", "M", Gender.FEMALE, UserType.EDITOR);
        users[4] = UserManager.getInstance().create(1004, "user4@semanticsquare.com", "test", "Dheeru", "M", Gender.MALE, UserType.CHIEF_EDITOR);
    }

    public static void loadWeblinks() {
        bookmarks[0][0] = BookmarkManager.getInstance().createWebLink(2000, "Taming Tiger, Part 2", "http://www.javaworld.com/article/2072759/core-java/taming-tiger--part-2.html", "http://www.javaworld.com");
        bookmarks[0][1] = BookmarkManager.getInstance().createWebLink(2001, "How do I import a pre-existing Java project into Eclipse and get up and running?", "http://stackoverflow.com/questions/142863/how-do-i-import-a-pre-existing-java-project-into-eclipse-and-get-up-and-running", "http://www.stackoverflow.com");
        bookmarks[0][2] = BookmarkManager.getInstance().createWebLink(2002, "Interface vs Abstract Class", "http://mindprod.com/jgloss/interfacevsabstract.html", "http://mindprod.com");
        bookmarks[0][3] = BookmarkManager.getInstance().createWebLink(2003, "NIO tutorial by Greg Travis", "http://cs.brown.edu/courses/cs161/papers/j-nio-l-travis.pdf", "http://cs.brown.edu");
        bookmarks[0][4] = BookmarkManager.getInstance().createWebLink(2004, "Virtual Hosting and Tomcat", "http://tomcat.apache.org/tomcat-6.0-doc/virtual-hosting-howto.html", "http://tomcat.apache.org");
    }

    public static void loadMovies() {
        bookmarks[1][0] = BookmarkManager.getInstance().createMovie(3000, "Citizen Kane", "http://www.imdb.com/title/tt0033467/mediaviewer/rm1010560256", 1941, new String[] {"Orson Welles", "Joseph Cotten"}, new String[] {"Orson Welles"}, MovieGenre.DRAMA, 8.5);
        bookmarks[1][1] = BookmarkManager.getInstance().createMovie(3001, "The Grapes of Wrath", "http://www.imdb.com/title/tt003255", 1940, new String[] {"Henry Fonda", "Jane Darwell"}, new String[] {"John Ford"}, MovieGenre.DRAMA, 8.2);
        bookmarks[1][2] = BookmarkManager.getInstance().createMovie(3002, "A Touch of Greatness", "http://www.imdb.com/title/tt0348914/mediaviewer/rm665864448", 2004, new String[] {"Albert Cullum"}, new String[] {"Leslie Sullivan"}, MovieGenre.DOCUMENTARIES, 7.3);
        bookmarks[1][3] = BookmarkManager.getInstance().createMovie(3003, "The Big Bang Theory", "http://www.imdb.com/title/tt0898266/mediaviewer/rm1493385216", 2007, new String[] {"Johnny Galecki", "Jim Parsons"}, new String[] {"Chuck Lorre", "Bill Prady"}, MovieGenre.COMEDY, 8.7);
        bookmarks[1][4] = BookmarkManager.getInstance().createMovie(3004, "Ikiru", "http://www.imdb.com/title/tt0044741/mediaviewer/rm401896960", 1952, new String[] {"Takashi Shimura", "Minoru Chiaki"}, new String[] {"Akira Kurosawa"}, MovieGenre.DRAMA, 8.4);
    }

    public static void loadBooks(){
        bookmarks[2][0] = BookmarkManager.getInstance().createBook(4000, 1954, "J. B. Lippincott & Co.", new String[] {"J. R. R. Tolkien"}, "Fantasy", 4.8);
        bookmarks[2][1] = BookmarkManager.getInstance().createBook(4001, 1960, "J. B. Lippincott & Co.", new String[] {"Harper Lee"}, "Fiction", 4.3);
        bookmarks[2][2] = BookmarkManager.getInstance().createBook(4002, 1951, "Secker & Warburg", new String[] {"George Orwell"}, "Dystopian", 4.2);
        bookmarks[2][3] = BookmarkManager.getInstance().createBook(4004, 1965, "Harcourt, Brace & World", new String[] {"Frank Herbert"}, "Science Fiction", 4.6);
        bookmarks[2][4] = BookmarkManager.getInstance().createBook(4005, 1953, "Harcourt, Brace & World", new String[] {"Ray Bradbury"}, "Science Fiction", 4.0);

    }


}
