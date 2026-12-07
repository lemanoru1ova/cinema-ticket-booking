import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainContainer;

    private FileService fileService;
    private MovieService movieService;
    private BookingService bookingService;

    private HomePanel homePanel;
    private MoviePanel moviePanel;
    private ShowtimePanel showtimePanel;
    private SeatSelectionPanel seatSelectionPanel;
    private BookingPanel bookingPanel;
    private TicketPanel ticketPanel;
    private MyBookingsPanel myBookingsPanel;

    public static final String PAGE_HOME       = "home";
    public static final String PAGE_MOVIES     = "movies";
    public static final String PAGE_SHOWTIMES  = "showtimes";
    public static final String PAGE_SEATS      = "seats";
    public static final String PAGE_BOOKING    = "booking";
    public static final String PAGE_TICKET     = "ticket";
    public static final String PAGE_MYBOOKINGS = "mybookings";

    private Movie selectedMovie;
    private Showtime selectedShowtime;
    private ArrayList<String> selectedSeats;
    private Booking lastBooking;

    public MainFrame() {
        setTitle("Cinema Ticket Booking System");
        setSize(1000, 700);
        setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        this.fileService = new FileService();
        this.movieService = new MovieService(fileService);
        this.bookingService = new BookingService(fileService);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);
        mainContainer.setBackground(UITheme.BG_COLOR);

        homePanel = new HomePanel(this);
        moviePanel = new MoviePanel(this);
        showtimePanel = new ShowtimePanel(this);
        seatSelectionPanel = new SeatSelectionPanel(this);
        bookingPanel = new BookingPanel(this);
        ticketPanel = new TicketPanel(this);
        myBookingsPanel = new MyBookingsPanel(this);

        mainContainer.add(homePanel, PAGE_HOME);
        mainContainer.add(moviePanel, PAGE_MOVIES);
        mainContainer.add(showtimePanel, PAGE_SHOWTIMES);
        mainContainer.add(seatSelectionPanel, PAGE_SEATS);
        mainContainer.add(bookingPanel, PAGE_BOOKING);
        mainContainer.add(ticketPanel, PAGE_TICKET);
        mainContainer.add(myBookingsPanel, PAGE_MYBOOKINGS);

        add(mainContainer);
        showPage(PAGE_HOME);
    }

    public void showPage(String pageName) {
        if (pageName.equals(PAGE_MOVIES)) {
            moviePanel.refresh();
        } else if (pageName.equals(PAGE_MYBOOKINGS)) {
            myBookingsPanel.refresh();
        }

        cardLayout.show(mainContainer, pageName);
    }

    public void refreshShowtimePanel() {
        showtimePanel.refresh();
    }

    public void refreshSeatPanel() {
        seatSelectionPanel.refresh();
    }

    public void refreshBookingPanel() {
        bookingPanel.refresh();
    }

    public void refreshTicketPanel() {
        ticketPanel.refresh();
    }

    public FileService getFileService() { return fileService; }
    public MovieService getMovieService() { return movieService; }
    public BookingService getBookingService() { return bookingService; }

    public Movie getSelectedMovie() { return selectedMovie; }
    public void setSelectedMovie(Movie m) { this.selectedMovie = m; }

    public Showtime getSelectedShowtime() { return selectedShowtime; }
    public void setSelectedShowtime(Showtime s) { this.selectedShowtime = s; }

    public ArrayList<String> getSelectedSeats() { return selectedSeats; }
    public void setSelectedSeats(ArrayList<String> s) { this.selectedSeats = s; }

    public Booking getLastBooking() { return lastBooking; }
    public void setLastBooking(Booking b) { this.lastBooking = b; }
}