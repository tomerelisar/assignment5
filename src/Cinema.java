import java.util.Objects;

public class Cinema {
    private Movie[] movies = new Movie[10];

    public boolean addMovie(Movie movie)
    {
        if(movie == null)
            return false;

        for(int i = 0; i < 10; i++) {
            if (movies[i] == null) {
                movies[i] = movie;
                return true;
            }
        }
        return false;
    }

    public Movie findMovie(String title)
    {
        for (Movie movie : movies)
        {
            if(movie.getTitle().equalsIgnoreCase(title))
                return movie;
        }
        return null;
    }

    public void printMovies()
    {
        for (Movie movie : movies)
        {
            if(movie == null)
                return;
            System.out.println(movie.getTitle());
        }
    }

    public void printMovies(String genre)
    {
        for (Movie movie : movies)
        {
            if(movie == null)
                return;
            if(movie.getGenre().toString().equalsIgnoreCase(genre))
                System.out.println(movie.getTitle());
        }
    }

    public double getAverageDuration()
    {
        int count = 0;
        double average = 0;
        for (Movie movie : movies)
        {
            if (movie != null)
            {
                count++;
                average += movie.getDuration();
            }
        }
        if (count == 0)
            return 0.0;
        average /= count;
        return average;
    }
}
