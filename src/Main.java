//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema();
        Movie shrek = new Movie("Shrek", 90);
        Movie minions = new Movie("Minions", 100);
        Movie white = new Movie("White Chicks", 150, Movie.Genre.Comedy);
        Movie star = new Movie("Star Wars", 140, Movie.Genre.SciFi);
        cinema.addMovie(shrek);
        cinema.addMovie(minions);
        cinema.addMovie(white);
        cinema.addMovie(star);

        cinema.printMovies();
        cinema.printMovies("comedy");
        System.out.println(cinema.getAverageDuration());

        System.out.println(cinema.findMovie("sTar WARS").getTitle().toString());
    }

}