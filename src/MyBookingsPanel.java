import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class MyBookingsPanel extends JPanel {

    private MainFrame mainFrame;
    private JTable bookingsTable;
    private DefaultTableModel tableModel;
    private ArrayList<Booking> bookings;

    public MyBookingsPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setBackground(UITheme.BG_COLOR);
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(UITheme.BG_COLOR);

        JLabel title = UITheme.createTitleLabel("Bookings");
        topPanel.add(title, BorderLayout.WEST);

        JButton backBtn = UITheme.createButton("← Back", UITheme.CARD_COLOR, UITheme.TEXT_COLOR);
        backBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.showPage(MainFrame.PAGE_HOME);
            }
        });
        topPanel.add(backBtn, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"Booking ID", "Customer", "Showtime ID", "Seats", "Total (AZN)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        bookingsTable = new JTable(tableModel);
        styleTable(bookingsTable);

        JScrollPane scrollPane = new JScrollPane(bookingsTable);
        scrollPane.getViewport().setBackground(UITheme.CARD_COLOR);
        scrollPane.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_COLOR));
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(UITheme.BG_COLOR);

        JButton cancelBtn = UITheme.createButton(
                "🗑️ Cancel Selected Booking", UITheme.RED, UITheme.TEXT_COLOR
        );
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cancelSelectedBooking();
            }
        });
        bottomPanel.add(cancelBtn);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void refresh() {
        tableModel.setRowCount(0);
        bookings = mainFrame.getBookingService().getAllBookings();

        for (Booking b : bookings) {
            Object[] row = {
                    b.getBookingId(),
                    b.getCustomerFullName(),
                    b.getShowtimeId(),
                    b.getSeatNumbers(),
                    String.format("%.2f", b.getTotalPrice())
            };
            tableModel.addRow(row);
        }
    }

    private void cancelSelectedBooking() {
        int row = bookingsTable.getSelectedRow();
        if (row < 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Please select a booking.",
                    "Warning", javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Booking b = bookings.get(row);

        int confirm = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel this booking?\n\n" +
                        "Booking ID: " + b.getBookingId() + "\n" +
                        "Seats: " + b.getSeatNumbers(),
                "Confirm",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (confirm != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }

        boolean ok = mainFrame.getBookingService().cancelBooking(b.getBookingId());

        if (ok) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Booking cancelled successfully. Seats released.",
                    "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE
            );
            refresh();
        } else {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Failed to cancel booking.",
                    "Error", javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void styleTable(JTable table) {
        table.setBackground(UITheme.CARD_COLOR);
        table.setForeground(UITheme.TEXT_COLOR);
        table.setFont(UITheme.FONT_BODY);
        table.setRowHeight(30);
        table.setGridColor(UITheme.BORDER_COLOR);
        table.setSelectionBackground(UITheme.GOLD);
        table.setSelectionForeground(UITheme.BG_COLOR);
        table.getTableHeader().setBackground(UITheme.BORDER_COLOR);
        table.getTableHeader().setForeground(UITheme.TEXT_COLOR);
        table.getTableHeader().setFont(UITheme.FONT_SUBTITLE);
        table.setFillsViewportHeight(true);
    }
}