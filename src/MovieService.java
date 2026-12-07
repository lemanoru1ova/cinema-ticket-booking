import java.util.ArrayList;
import java.util.HashMap;

public class MovieService {

    private FileService fileService;

    private ArrayList<Movie> movies;

    private HashMap<String, ArrayList<Showtime>> showtimesByMovie;

    public MovieService(FileService fileService) {
        this.fileService = fileService;
        this.movies = new ArrayList<>();
        this.showtimesByMovie = new HashMap<>();
        loadMovies();
        loadShowtimes();
    }

    private void loadMovies() {
        ArrayList<String> lines = fileService.readLines(FileService.MOVIES_FILE);

        for (String line : lines) {
            String[] parts = line.split("\\|");

            if (parts.length < 6) {
                System.out.println("[MovieService] Wrong movie line: " + line);
                continue;
            }

            try {
                String id = parts[0];
                String title = parts[1];
                String genre = parts[2];
                int duration = Integer.parseInt(parts[3]);   // String -> int
                String ageRating = parts[4];
                String description = parts[5];

                Movie movie = new Movie(id, title, genre, duration, ageRating, description);
                movies.add(movie);

            } catch (NumberFormatException e) {
                System.out.println("[MovieService] Number format error: " + line);
            }
        }

        System.out.println("[MovieService] " + movies.size() + " films loaded.");
    }

    private void loadShowtimes() {
        ArrayList<String> lines = fileService.readLines(FileService.SHOWTIMES_FILE);

        for (String line : lines) {
            String[] parts = line.split("\\|");

            if (parts.length < 6) {
                System.out.println("[MovieService] Wrong showtime line: " + line);
                continue;
            }

            try {
                String id = parts[0];
                String movieId = parts[1];
                String date = parts[2];
                String time = parts[3];
                String hall = parts[4];
                double price = Double.parseDouble(parts[5]);

                Showtime showtime = new Showtime(id, movieId, date, time, hall, price);

                ArrayList<Showtime> list = showtimesByMovie.get(movieId);

                if (list == null) {
                    list = new ArrayList<>();
                    showtimesByMovie.put(movieId, list);
                }

                list.add(showtime);

            } catch (NumberFormatException e) {
                System.out.println("[MovieService] Number format error: " + line);
            }
        }

        int totalShowtimes = 0;
        for (ArrayList<Showtime> list : showtimesByMovie.values()) {
            totalShowtimes += list.size();
        }
        System.out.println("[MovieService] " + totalShowtimes + " showtimes loaded.");
    }

    public ArrayList<Movie> getAllMovies() {
        return movies;
    }

    public Movie getMovieById(String movieId) {
        for (Movie m : movies) {
            if (m.getId().equals(movieId)) {
                return m;
            }
        }
        return null;
    }

    public ArrayList<Showtime> getShowtimesFor(String movieId) {
        ArrayList<Showtime> list = showtimesByMovie.get(movieId);
        if (list == null) {
            return new ArrayList<>();
        }
        return list;
    }

    public Showtime getShowtimeById(String showtimeId) {
        for (ArrayList<Showtime> list : showtimesByMovie.values()) {
            for (Showtime st : list) {
                if (st.getId().equals(showtimeId)) {
                    return st;
                }
            }
        }
        return null;
    }
}