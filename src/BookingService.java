import java.util.ArrayList;
import java.util.HashMap;

public class BookingService {

    private FileService fileService;

    private ArrayList<Booking> bookings;

    private HashMap<String, ArrayList<String>> reservedSeatsByShowtime;

    public BookingService(FileService fileService) {
        this.fileService = fileService;
        this.bookings = new ArrayList<>();
        this.reservedSeatsByShowtime = new HashMap<>();
        loadBookings();
    }

    private void loadBookings() {
        ArrayList<String> lines = fileService.readLines(FileService.BOOKINGS_FILE);

        for (String line : lines) {
            Booking booking = Booking.fromFileLine(line);
            if (booking == null) {
                continue;
            }

            bookings.add(booking);

            String showtimeId = booking.getShowtimeId();
            String seatsStr = booking.getSeatNumbers();

            String[] seats = seatsStr.split(",");

            ArrayList<String> list = reservedSeatsByShowtime.get(showtimeId);
            if (list == null) {
                list = new ArrayList<>();
                reservedSeatsByShowtime.put(showtimeId, list);
            }

            for (String s : seats) {
                String trimmed = s.trim();
                if (!trimmed.isEmpty()) {
                    list.add(trimmed);
                }
            }
        }

        System.out.println("[BookingService] " + bookings.size() + " bookings loaded.");
    }

    public ArrayList<String> getReservedSeats(String showtimeId) {
        ArrayList<String> list = reservedSeatsByShowtime.get(showtimeId);
        if (list == null) {
            return new ArrayList<>();
        }
        return list;
    }

    public boolean isSeatAvailable(String showtimeId, String seatCode) {
        ArrayList<String> reserved = getReservedSeats(showtimeId);
        return !reserved.contains(seatCode);
    }

    public Booking createBooking(String name, String surname,
                                 String showtimeId,
                                 ArrayList<String> seatList,
                                 double ticketPrice) {

        if (seatList == null || seatList.isEmpty()) {
            System.out.println("[BookingService] No seats selected.");
            return null;
        }

        for (String seat : seatList) {
            if (!isSeatAvailable(showtimeId, seat)) {
                System.out.println("[BookingService] Seat is already taken: " + seat);
                return null;
            }
        }

        if (name == null || name.trim().isEmpty() ||
                surname == null || surname.trim().isEmpty()) {
            System.out.println("[BookingService] Name and surname cannot be empty.");
            return null;
        }

        if (name.contains("|") || surname.contains("|")) {
            System.out.println("[BookingService] Name and surname cannot contain '|'.");
            return null;
        }

        String bookingId = "BK-" + System.currentTimeMillis();

        StringBuilder seatsStr = new StringBuilder();
        for (int i = 0; i < seatList.size(); i++) {
            if (i > 0) {
                seatsStr.append(",");
            }
            seatsStr.append(seatList.get(i));
        }

        double totalPrice = seatList.size() * ticketPrice;

        Booking booking = new Booking(
                bookingId, name, surname,
                showtimeId, seatsStr.toString(), totalPrice
        );

        bookings.add(booking);

        ArrayList<String> reserved = reservedSeatsByShowtime.get(showtimeId);
        if (reserved == null) {
            reserved = new ArrayList<>();
            reservedSeatsByShowtime.put(showtimeId, reserved);
        }
        for (String seat : seatList) {
            reserved.add(seat);
        }

        fileService.appendLine(FileService.BOOKINGS_FILE, booking.toFileLine());

        System.out.println("[BookingService] Booking created: " + bookingId);
        return booking;
    }

    public boolean cancelBooking(String bookingId) {

        Booking target = null;
        for (Booking b : bookings) {
            if (b.getBookingId().equals(bookingId)) {
                target = b;
                break;
            }
        }

        if (target == null) {
            System.out.println("[BookingService] Booking not found: " + bookingId);
            return false;
        }

        String showtimeId = target.getShowtimeId();
        String[] seats = target.getSeatNumbers().split(",");

        ArrayList<String> reserved = reservedSeatsByShowtime.get(showtimeId);
        if (reserved != null) {
            for (String s : seats) {
                reserved.remove(s.trim());
            }
        }

        bookings.remove(target);

        rewriteBookingsFile();

        System.out.println("[BookingService] Booking cancelled: " + bookingId);
        return true;
    }

    private void rewriteBookingsFile() {
        ArrayList<String> lines = new ArrayList<>();
        for (Booking b : bookings) {
            lines.add(b.toFileLine());
        }
        fileService.writeLines(FileService.BOOKINGS_FILE, lines);
    }

    public ArrayList<Booking> getAllBookings() {
        return bookings;
    }

    public ArrayList<Booking> getBookingsByCustomer(String fullName) {
        ArrayList<Booking> result = new ArrayList<>();
        for (Booking b : bookings) {
            if (b.getCustomerFullName().equalsIgnoreCase(fullName)) {
                result.add(b);
            }
        }
        return result;
    }
}