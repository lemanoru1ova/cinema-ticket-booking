import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MoviePanel extends JPanel {

    private MainFrame mainFrame;
    private JTable movieTable;
    private DefaultTableModel tableModel;
    private ArrayList<Movie> movies;

    public MoviePanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setBackground(UITheme.BG_COLOR);
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(UITheme.BG_COLOR);

        JLabel title = UITheme.createTitleLabel("Films");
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

        String[] columns = {"ID", "Title", "Genre", "Duration", "Age Rating", "Description"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        movieTable = new JTable(tableModel);
        styleTable(movieTable);

        JScrollPane scrollPane = new JScrollPane(movieTable);
        scrollPane.getViewport().setBackground(UITheme.CARD_COLOR);
        scrollPane.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_COLOR));
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(UITheme.BG_COLOR);

        JButton viewShowtimesBtn = UITheme.createButton(
                "View Showtimes →", UITheme.GOLD, UITheme.BG_COLOR
        );
        viewShowtimesBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openSelectedMovieShowtimes();
            }
        });
        bottomPanel.add(viewShowtimesBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        movieTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openSelectedMovieShowtimes();
                }
            }
        });
    }

    public void refresh() {
        tableModel.setRowCount(0);

        movies = mainFrame.getMovieService().getAllMovies();

        for (Movie m : movies) {
            Object[] row = {
                    m.getId(),
                    m.getTitle(),
                    m.getGenre(),
                    m.getDuration() + " mins",
                    m.getAgeRating(),
                    m.getDescription()
            };
            tableModel.addRow(row);
        }
    }

    private void openSelectedMovieShowtimes() {
        int row = movieTable.getSelectedRow();
        if (row < 0) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Please select a movie.",
                    "Warning",
                    javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Movie selected = movies.get(row);
        mainFrame.setSelectedMovie(selected);

        mainFrame.refreshShowtimePanel();
        mainFrame.showPage(MainFrame.PAGE_SHOWTIMES);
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