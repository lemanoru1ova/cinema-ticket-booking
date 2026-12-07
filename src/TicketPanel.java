import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TicketPanel extends JPanel {

    private MainFrame mainFrame;
    private JLabel bookingIdLabel;
    private JLabel customerLabel;
    private JLabel movieLabel;
    private JLabel showtimeLabel;
    private JLabel seatsLabel;
    private JLabel totalLabel;

    public TicketPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setBackground(UITheme.BG_COLOR);
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Your Ticket is Ready!");
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.GREEN);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel topPanel = new JPanel();
        topPanel.setBackground(UITheme.BG_COLOR);
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.add(title);
        add(topPanel, BorderLayout.NORTH);

        JPanel ticketCard = new JPanel();
        ticketCard.setBackground(UITheme.CARD_COLOR);
        ticketCard.setLayout(new BoxLayout(ticketCard, BoxLayout.Y_AXIS));
        ticketCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.GOLD, 2),
                BorderFactory.createEmptyBorder(25, 40, 25, 40)
        ));
        ticketCard.setMaximumSize(new Dimension(500, 400));

        bookingIdLabel = createTicketLine(ticketCard, "Booking ID:", UITheme.GOLD);
        customerLabel  = createTicketLine(ticketCard, "Customer:", UITheme.TEXT_COLOR);
        movieLabel     = createTicketLine(ticketCard, "Movie:", UITheme.TEXT_COLOR);
        showtimeLabel  = createTicketLine(ticketCard, "Showtime:", UITheme.TEXT_COLOR);
        seatsLabel     = createTicketLine(ticketCard, "Seats:", UITheme.TEXT_COLOR);
        totalLabel     = createTicketLine(ticketCard, "Total:", UITheme.GOLD);

        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerWrapper.setBackground(UITheme.BG_COLOR);
        centerWrapper.add(ticketCard);
        add(centerWrapper, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(UITheme.BG_COLOR);

        JButton doneBtn = UITheme.createButton(
                "Done → Home Page", UITheme.GOLD, UITheme.BG_COLOR
        );
        doneBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.showPage(MainFrame.PAGE_HOME);
            }
        });
        bottomPanel.add(doneBtn);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JLabel createTicketLine(JPanel parent, String title, java.awt.Color valueColor) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        row.setBackground(UITheme.CARD_COLOR);

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(UITheme.FONT_SUBTITLE);
        titleLbl.setForeground(UITheme.MUTED_TEXT);
        titleLbl.setPreferredSize(new Dimension(120, 25));
        row.add(titleLbl);

        JLabel valueLbl = new JLabel("-");
        valueLbl.setFont(UITheme.FONT_BODY);
        valueLbl.setForeground(valueColor);
        row.add(valueLbl);

        parent.add(row);
        parent.add(Box.createRigidArea(new Dimension(0, 8)));

        return valueLbl;
    }

    public void refresh() {
        Booking b = mainFrame.getLastBooking();
        if (b == null) {
            return;
        }

        bookingIdLabel.setText(b.getBookingId());
        customerLabel.setText(b.getCustomerFullName());

        Showtime st = mainFrame.getMovieService().getShowtimeById(b.getShowtimeId());
        if (st != null) {
            Movie m = mainFrame.getMovieService().getMovieById(st.getMovieId());
            movieLabel.setText(m != null ? m.getTitle() : "-");
            showtimeLabel.setText(st.getDate() + " " + st.getTime() +
                    " (" + st.getHall() + ")");
        }

        seatsLabel.setText(b.getSeatNumbers());
        totalLabel.setText(String.format("%.2f", b.getTotalPrice()) + " AZN");
    }
}