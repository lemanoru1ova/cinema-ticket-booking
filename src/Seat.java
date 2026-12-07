public class Seat {

    private int row;
    private int number;
    private boolean reserved;

    public Seat(int row, int number) {
        this.row = row;
        this.number = number;
        this.reserved = false;
    }

    public int getRow() {
        return row;
    }

    public int getNumber() {
        return number;
    }

    public boolean isReserved() {
        return reserved;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setReserved(boolean reserved) {
        this.reserved = reserved;
    }

    public String getSeatCode() {
        char rowLetter = (char) ('A' + row);
        int seatNumber = number + 1;
        return "" + rowLetter + seatNumber;
    }

    @Override
    public String toString() {
        return getSeatCode() + (reserved ? " [RESERVED]" : " [AVAILABLE]");
    }
}