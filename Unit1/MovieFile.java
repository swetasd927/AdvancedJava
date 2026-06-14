import java.io.*;

class Movie {
    String name;
    String genre;

    Movie(String name, String genre) {
        this.name = name;
        this.genre = genre;
    }
}

public class MovieFile {
    public static void main(String[] args) throws IOException {

        Movie m1 = new Movie("Home Alone", "Comedy");
        Movie m2 = new Movie("Titanic", "Romance");
        Movie m3 = new Movie("Mr Bean", "Comedy");

        FileWriter fw = new FileWriter("COM.DAT");

        Movie[] movies = {m1, m2, m3};

        for (Movie m : movies) {
            if (m.genre.equalsIgnoreCase("Comedy")) {
                fw.write(m.name + " - " + m.genre + "\n");
            }
        }

        fw.close();

        System.out.println("Comedy movies written to COM.DAT");
    }
}