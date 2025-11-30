package movies;
import java.util.Arrays;

public class MovieTest {

    public static void main(String[] args){
        Movie[] imdb = new Movie[4];

        imdb[0] = Movie.fromLine("The Blacklist;Joe Carnahan;2013;Thriller");
        imdb[1] = Movie.fromLine("The Woman In Cabin 10;Simon Stone;2013;Horror");
        imdb[2] = Movie.fromLine("Beauty In Black;Tyler Perry;2013;Drama");
        imdb[3] = Movie.fromLine("Bridgerton;Tom Verica;2019;Drama;9");

     Arrays.sort(imdb);

    System.out.println("-- Sorted by default order --");

    System.out.println();
     for (Movie m: imdb){
         System.out.println(m);
     }

     System.out.println();

     Arrays.sort(imdb, new Movie.MovieComparator());
     System.out.println(" -- Sorted by alternate order \n");

     for(Movie m: imdb){
         System.out.println(m);
     }

     System.out.println("I could never watch " + Movie.Genre.HORROR + " movies");

    }
}
