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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class ShowtimePanel extends JPanel {

    private MainFrame mainFrame;
    private JLabel titleLabel;
    private JTable showtimeTable;
    private DefaultTableModel tableModel;
    private ArrayList<Showtime> showtimes;

    public ShowtimePanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setBackground(UITheme.BG_COLOR);
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(UITheme.BG_COLOR);

        titleLabel = UITheme.createTitleLabel("Showtimes");
        topPanel.add(titleLabel, BorderLayout.WEST);

        JButton backBtn = UITheme.createButton("← Back", UITheme.CARD_COLOR, UITheme.TEXT_COLOR);
        backBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.showPage(MainFrame.PAGE_MOVIES);
            }
        });
        topPanel.add(backBtn, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Date", "Time", "Hall", "Price (AZN)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        showtimeTable = new JTable(tableModel);
        styleTable(showtimeTable);

        JScrollPane scrollPane = new JScrollPane(showtimeTable);
        scrollPane.getViewport().setBackground(UITheme.CARD_COLOR);
        scrollPane.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_COLOR));
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(UITheme.BG_COLOR);

        JButton selectBtn = UITheme.createButton(
                "Select Seats →", UITheme.GOLD, UITheme.BG_COLOR
        );
        selectBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openSelectedShowtimeSeats();
            }
        });
        bottomPanel.add(selectBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        showtimeTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openSelectedShowtimeSeats();
                }
            }
        });
    }

    public void refresh() {
        Movie movie = mainFrame.getSelectedMovie();
        if (movie == null) {
            return;
        }

        titleLabel.setText(movie.getTitle() + " - Showtimes");

        tableModel.setRowCount(0);
        showtimes = mainFrame.getMovieService().getShowtimesFor(movie.getId());

        for (Showtime st : showtimes) {
            Object[] row = {
                    st.getId(),
                    st.getDate(),
                    st.getTime(),
                    st.getHall(),
                    String.format("%.2f", st.getTicketPrice())
            };
            tableModel.addRow(row);
        }

        if (showtimes.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "No showtimes available for this movie.",
                    "Information",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void openSelectedShowtimeSeats() {
        int row = showtimeTable.getSelectedRow();
        if (row < 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Please select a showtime.",
                    "Warning", javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Showtime selected = showtimes.get(row);
        mainFrame.setSelectedShowtime(selected);

        mainFrame.refreshSeatPanel();
        mainFrame.showPage(MainFrame.PAGE_SEATS);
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