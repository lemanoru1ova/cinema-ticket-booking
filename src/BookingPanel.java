import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class BookingPanel extends JPanel {

    private MainFrame mainFrame;
    private JLabel summaryLabel;
    private JTextField nameField;
    private JTextField surnameField;
    private JLabel totalLabel;

    public BookingPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setBackground(UITheme.BG_COLOR);
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(UITheme.BG_COLOR);

        JLabel title = UITheme.createTitleLabel("Booking Information");
        topPanel.add(title, BorderLayout.WEST);

        JButton backBtn = UITheme.createButton("← Back", UITheme.CARD_COLOR, UITheme.TEXT_COLOR);
        backBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.showPage(MainFrame.PAGE_SEATS);
            }
        });
        topPanel.add(backBtn, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(UITheme.BG_COLOR);
        centerPanel.setLayout(new GridLayout(6, 1, 10, 10));

        summaryLabel = new JLabel("Selected Seats: -");
        summaryLabel.setFont(UITheme.FONT_BODY);
        summaryLabel.setForeground(UITheme.TEXT_COLOR);
        centerPanel.add(summaryLabel);

        totalLabel = new JLabel("Total: -");
        totalLabel.setFont(UITheme.FONT_SUBTITLE);
        totalLabel.setForeground(UITheme.GOLD);
        centerPanel.add(totalLabel);

        centerPanel.add(new JLabel(""));

        JLabel nameLbl = new JLabel("Name:");
        nameLbl.setFont(UITheme.FONT_BODY);
        nameLbl.setForeground(UITheme.TEXT_COLOR);
        centerPanel.add(nameLbl);

        nameField = new JTextField();
        nameField.setFont(UITheme.FONT_BODY);
        nameField.setBackground(UITheme.CARD_COLOR);
        nameField.setForeground(UITheme.TEXT_COLOR);
        nameField.setCaretColor(UITheme.GOLD);
        nameField.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        centerPanel.add(nameField);

        JLabel surnameLbl = new JLabel("Surname:");
        surnameLbl.setFont(UITheme.FONT_BODY);
        surnameLbl.setForeground(UITheme.TEXT_COLOR);
        centerPanel.add(surnameLbl);

        surnameField = new JTextField();
        surnameField.setFont(UITheme.FONT_BODY);
        surnameField.setBackground(UITheme.CARD_COLOR);
        surnameField.setForeground(UITheme.TEXT_COLOR);
        surnameField.setCaretColor(UITheme.GOLD);
        surnameField.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        centerPanel.add(surnameField);

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(UITheme.BG_COLOR);

        JButton confirmBtn = UITheme.createButton(
                "✓ Confirm Booking", UITheme.GOLD, UITheme.BG_COLOR
        );
        confirmBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmBooking();
            }
        });
        bottomPanel.add(confirmBtn);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void refresh() {
        Showtime st = mainFrame.getSelectedShowtime();
        ArrayList<String> seats = mainFrame.getSelectedSeats();

        if (st == null || seats == null) {
            return;
        }

        summaryLabel.setText("Selected Seats: " + String.join(", ", seats));
        double total = seats.size() * st.getTicketPrice();
        totalLabel.setText("Total: " + String.format("%.2f", total) + " AZN");

        nameField.setText("");
        surnameField.setText("");
        nameField.requestFocus();
    }

    private void confirmBooking() {
        String name = nameField.getText().trim();
        String surname = surnameField.getText().trim();

        if (name.isEmpty() || surname.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Name and surname cannot be empty.",
                    "Warning", javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Showtime st = mainFrame.getSelectedShowtime();
        ArrayList<String> seats = mainFrame.getSelectedSeats();

        if (st == null || seats == null || seats.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Showtime or seats not selected.",
                    "Error", javax.swing.JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        Booking booking = mainFrame.getBookingService().createBooking(
                name, surname, st.getId(), seats, st.getTicketPrice()
        );

        if (booking == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Booking could not be created. Seats may already be taken.",
                    "Error", javax.swing.JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        mainFrame.setLastBooking(booking);
        mainFrame.refreshTicketPanel();
        mainFrame.showPage(MainFrame.PAGE_TICKET);
    }
}