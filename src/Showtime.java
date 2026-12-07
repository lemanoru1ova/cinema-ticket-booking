public class Showtime {
    private String id;
    private String movieId;
    private String date;
    private String time;
    private String hall;
    private double ticketPrice;

    public Showtime(String id, String movieId, String date,
                    String time, String hall, double ticketPrice) {
        this.id = id;
        this.movieId = movieId;
        this.date = date;
        this.time = time;
        this.hall = hall;
        this.ticketPrice = ticketPrice;
    }

    public String getId() {
        return id;
    }

    public String getMovieId() {
        return movieId;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getHall() {
        return hall;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setMovieId(String movieId) {
        this.movieId = movieId;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setHall(String hall) {
        this.hall = hall;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public String getDisplayText() {
        return date + " " + time + " - " + hall + " - " + ticketPrice + " AZN";
    }

    @Override
    public String toString() {
        return getDisplayText();
    }
}