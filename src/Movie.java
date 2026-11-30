import java.security.UnrecoverableKeyException;
public class Movie {
    public enum Genre {UnKnown, Action, Romcom, Comedy, SciFi}
    private String title;
    private int id;
    private int duration;
    private static int nextId = 1000;
    private Genre genre;

    public Movie(String title, int duration) {
        this.title = title;
        if (duration <= 0)
            duration = 90;
        this.duration = duration;
        this.id = nextId++;
        this.genre = Genre.UnKnown;
    }

    public Movie(String title, int duration, Genre genre) {
        this.title = title;
        if (duration <= 0)
            duration = 90;
        this.duration = duration;
        this.id = nextId++;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public int getId() {
        return id;
    }

    public int getDuration() {
        return duration;
    }

    public static int getNextId() {
        return nextId;
    }

    public Genre getGenre() {
        return genre;
    }

    public Movie setTitle(String title) {
        this.title = title;
        return this;
    }

    public Movie setDuration(int duration) {
        if (duration <= 0)
            duration = 90;
        this.duration = duration;
        return this;
    }

    public Movie setId(int id) {
        this.id = id;
        return this;
    }

    public Movie setGenre(Genre genre) {
        this.genre = genre;
        return this;
    }


}
