import java.util.Scanner;

class Movie {
    // a) Private instance variables
    private String movieTitle;
    private String director;
    private double rating;

    // b) Unparameterized constructor
    public Movie() {
        this.movieTitle = "";
        this.director = "";
        this.rating = 0.0;
    }

    // b) Parameterized constructor
    public Movie(String movieTitle, String director, double rating) {
        this.movieTitle = movieTitle;
        this.director = director;
        this.rating = rating;
    }

    // c) Update the movie's rating
    public void updateRating(double newRating) {
        this.rating = newRating;
    }

    // d) Check if rating is greater than or equal to 7.5
    public boolean isRecommended() {
        return this.rating >= 7.5;
    }

    // e) Accessor (getter) methods
    public String getMovieTitle() {
        return movieTitle;
    }

    public String getDirector() {
        return director;
    }

    public double getRating() {
        return rating;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // f) Read number of movies and create array
        System.out.print("Enter the number of movies: ");
        int n = input.nextInt();
        Movie[] movies = new Movie[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Movie " + (i + 1) + ":");
            input.nextLine(); // Clear newline buffer

            System.out.print("Movie Title: ");
            String title = input.nextLine();

            System.out.print("Director: ");
            String director = input.nextLine();

            System.out.print("Rating (0 - 10): ");
            double rating = input.nextDouble();

            movies[i] = new Movie(title, director, rating);
        }

        // Update the rating of one movie (e.g., the first movie)
        if (n > 0) {
            System.out.print("\nEnter new rating for \"" + movies[0].getMovieTitle() + "\": ");
            double newRating = input.nextDouble();
            movies[0].updateRating(newRating);
        }

        // Display information for all movies
        System.out.println("\n--- Movie Information ---");
        for (int i = 0; i < n; i++) {
            System.out.println("Movie " + (i + 1) + ":");
            System.out.println("  Title: " + movies[i].getMovieTitle());
            System.out.println("  Director: " + movies[i].getDirector());
            System.out.println("  Rating: " + movies[i].getRating());
            System.out.println("  Recommended: " + movies[i].isRecommended());
        }

        input.close();
    }
}