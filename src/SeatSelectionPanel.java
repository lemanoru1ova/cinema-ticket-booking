import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class SeatSelectionPanel extends JPanel {

    private static final int ROWS = 5;
    private static final int COLS = 8;

    private MainFrame mainFrame;
    private JLabel titleLabel;
    private JLabel infoLabel;

    private JButton[][] seatButtons;
    private Seat[][] seats;
    private ArrayList<String> selectedSeats;
    private ArrayList<String> reservedSeats;

    private JPanel seatsGridPanel;
    private Showtime currentShowtime;

    public SeatSelectionPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        this.selectedSeats = new ArrayList<>();
        this.seatButtons = new JButton[ROWS][COLS];
        this.seats = new Seat[ROWS][COLS];

        setBackground(UITheme.BG_COLOR);
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(UITheme.BG_COLOR);

        titleLabel = UITheme.createTitleLabel("Seat Selection");
        topPanel.add(titleLabel, BorderLayout.WEST);

        JButton backBtn = UITheme.createButton("← Back", UITheme.CARD_COLOR, UITheme.TEXT_COLOR);
        backBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.showPage(MainFrame.PAGE_SHOWTIMES);
            }
        });
        topPanel.add(backBtn, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        seatsGridPanel = new JPanel();
        seatsGridPanel.setBackground(UITheme.CARD_COLOR);
        seatsGridPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        seatsGridPanel.setLayout(new GridLayout(ROWS, COLS, 8, 8));

        createSeatButtons();

        add(seatsGridPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(UITheme.BG_COLOR);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        infoLabel = new JLabel("No seats selected.");
        infoLabel.setFont(UITheme.FONT_BODY);
        infoLabel.setForeground(UITheme.TEXT_COLOR);
        bottomPanel.add(infoLabel, BorderLayout.WEST);

        JButton continueBtn = UITheme.createButton(
                "Continue →", UITheme.GOLD, UITheme.BG_COLOR
        );
        continueBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                continueToBooking();
            }
        });

        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        btnWrapper.setBackground(UITheme.BG_COLOR);
        btnWrapper.add(continueBtn);
        bottomPanel.add(btnWrapper, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void createSeatButtons() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                Seat seat = new Seat(r, c);
                seats[r][c] = seat;

                final int row = r;
                final int col = c;

                JButton btn = new JButton(seat.getSeatCode());
                btn.setFont(UITheme.FONT_SMALL);
                btn.setFocusPainted(false);
                btn.setOpaque(true);
                btn.setBorderPainted(false);
                btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
                btn.setPreferredSize(new Dimension(60, 40));

                btn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        onSeatClicked(row, col);
                    }
                });

                seatButtons[r][c] = btn;
                seatsGridPanel.add(btn);
            }
        }
    }

    public void refresh() {
        currentShowtime = mainFrame.getSelectedShowtime();
        if (currentShowtime == null) {
            return;
        }

        titleLabel.setText("🪑 " + currentShowtime.getDate() + " " +
                currentShowtime.getTime() + " — " + currentShowtime.getHall());

        selectedSeats.clear();

        reservedSeats = mainFrame.getBookingService().getReservedSeats(currentShowtime.getId());

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                String code = seats[r][c].getSeatCode();
                JButton btn = seatButtons[r][c];

                if (reservedSeats.contains(code)) {
                    btn.setBackground(UITheme.RED);
                    btn.setForeground(UITheme.TEXT_COLOR);
                    btn.setEnabled(false);
                } else {
                    btn.setBackground(UITheme.GREEN);
                    btn.setForeground(UITheme.BG_COLOR);
                    btn.setEnabled(true);
                }
            }
        }

        updateInfoLabel();
    }

    private void onSeatClicked(int row, int col) {
        String code = seats[row][col].getSeatCode();
        JButton btn = seatButtons[row][col];

        if (selectedSeats.contains(code)) {
            selectedSeats.remove(code);
            btn.setBackground(UITheme.GREEN);
            btn.setForeground(UITheme.BG_COLOR);
        } else {
            selectedSeats.add(code);
            btn.setBackground(UITheme.GOLD);
            btn.setForeground(UITheme.BG_COLOR);
        }

        updateInfoLabel();
    }

    private void updateInfoLabel() {
        if (selectedSeats.isEmpty()) {
            infoLabel.setText("No seats selected.");
            return;
        }

        double total = selectedSeats.size() * currentShowtime.getTicketPrice();

        infoLabel.setText("Selected: " + String.join(", ", selectedSeats) +
                "  |  Total: " + String.format("%.2f", total) + " AZN");
    }

    private void continueToBooking() {
        if (selectedSeats.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Please select at least one seat.",
                    "Warning", javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        mainFrame.setSelectedSeats(new ArrayList<>(selectedSeats));

        mainFrame.refreshBookingPanel();
        mainFrame.showPage(MainFrame.PAGE_BOOKING);
    }
}