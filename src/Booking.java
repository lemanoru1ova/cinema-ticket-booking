public class Booking {
    private String bookingId;
    private String name;
    private String surname;
    private String showtimeId;
    private String seatNumbers;
    private double totalPrice;

    public Booking(String bookingId,
                   String name,
                   String surname,
                   String showtimeId,
                   String seatNumbers,
                   double totalPrice)
    {
        this.bookingId = bookingId;
        this.name = name;
        this.surname = surname;
        this.showtimeId = showtimeId;
        this.seatNumbers = seatNumbers;
        this.totalPrice = totalPrice;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getShowtimeId() {
        return showtimeId;
    }

    public String getSeatNumbers() {
        return seatNumbers;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setShowtimeId(String showtimeId) {
        this.showtimeId = showtimeId;
    }

    public void setSeatNumbers(String seatNumbers) {
        this.seatNumbers = seatNumbers;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getCustomerFullName() {
        return name + " " + surname;
    }

    public String toFileLine() {
        return bookingId + "|" + name + "|" + surname + "|" +
                showtimeId + "|" + seatNumbers + "|" + totalPrice;
    }

    public static Booking fromFileLine(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 6) {
            return null;
        }
        String id = parts[0];
        String name = parts[1];
        String surname = parts[2];
        String showtimeId = parts[3];
        String seatNumbers = parts[4];
        double totalPrice = Double.parseDouble(parts[5]);
        return new Booking(id, name, surname, showtimeId, seatNumbers, totalPrice);
    }

    @Override
    public String toString() {
        return bookingId + " - " + getCustomerFullName() +
                " - Showtime: " + showtimeId +
                " - Seat: " + seatNumbers +
                " - " + totalPrice + " AZN";
    }
}