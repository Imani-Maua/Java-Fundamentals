package movies;

import java.util.Comparator;

public class Movie implements Comparable<Movie>{

        //these are the fields within the class Movie which define the objects that are created from this class
    private String title;
    private String director;
    private int year;
    private Genre genre;


    //this is a constructor whose one and only job is to create the object and pass values into the fields of the objects


    public Movie(String title, String director, int year, Genre genre) {
        this.title = title;
        this.director = director;
        this.year = year;
        this.genre = genre;
    }

    public static enum Genre{

        ACTION("Action"),
        DRAMA("Drama"),
        COMEDY("Comedy"),
        THRILLER("Thriller"),
        HORROR("Horror");

        private final String label;

        Genre(String label) {
            this.label = label;
        }

        @Override
        public String toString(){return label;}

        public static  Genre parseGenre(String text){
            for (Genre g: Genre.values()){
                if (g.label.equals(text)){
                    return g;
                }
            }
            return null;
        }
    }

    @Override
    public int compareTo(Movie other){
        if(this.year != other.year){
            return Integer.compare(this.year, other.year);
        }
        return this.title.compareTo(other.title);

    }

     //this method is going to help us for format the output. It is similar to Python's __string__ method
    @Override
    public String toString(){
       return title + " by " + director + " (" + year + ")" +  "- " + genre;
    }

    // we define getter methods as well which help us to read the fields in the class since they are only
    // accessible to the class itself
    public String getTitle(){return title;}
    public String getDirector(){return director;}
    public int getYear(){return year;}
    public Genre getGenre(){return genre;}

    public static Movie fromLine(String line){
        String [] parts = line.split(";");
        if (parts.length < 4 || parts.length > 5) {return null;}
        String title = parts[0];
        String director = parts[1];
        int year = Integer.parseInt(parts[2]);
        Genre genre = Genre.parseGenre(parts[3]);

        if (parts.length == 5){
            int rating = Integer.parseInt(parts[4]);
            return new MovieRating(title, director, year, genre, rating);
        }
        return new Movie(title, director, year, genre);
    }

    static class MovieComparator implements Comparator<Movie>{

        @Override
        public int compare(Movie m1, Movie m2){

            int genreCompare = m1.genre.label.compareTo(m2.genre.label);
            if(genreCompare != 0){
                return genreCompare;
            }

            if (m1.year != m2.year) {
                return Integer.compare(m2.year, m1.year);
            }
            return m1.title.compareTo(m2.title);
        }
    }



}


class MovieRating extends Movie{
    private final int rating;

    public MovieRating(String title,
                       String director,
                       int year,
                       Genre genre,
                       int rating) {
        super(title, director, year, genre);
        this.rating = rating;
    }

    public String toString(){
        return super.toString() + " | Rating: " + rating;
    }


}
