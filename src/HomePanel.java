import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import java.awt.Dimension;
import java.awt.Component;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class HomePanel extends JPanel {

    private MainFrame mainFrame;

    public HomePanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setBackground(UITheme.BG_COLOR);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(80, 60, 80, 60));

        JLabel title = new JLabel("CINEMA TICKET BOOKING");
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.GOLD);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        add(Box.createRigidArea(new Dimension(0, 15)));

        JLabel subtitle = new JLabel("Choose your movie and book your tickets easily.");
        subtitle.setFont(UITheme.FONT_BODY);
        subtitle.setForeground(UITheme.MUTED_TEXT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(subtitle);

        add(Box.createRigidArea(new Dimension(0, 50)));

        JButton browseBtn = UITheme.createButton(
                "Browse Movies", UITheme.GOLD, UITheme.BG_COLOR
        );
        browseBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        browseBtn.setMaximumSize(new Dimension(280, 50));
        browseBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.showPage(MainFrame.PAGE_MOVIES);
            }
        });
        add(browseBtn);

        add(Box.createRigidArea(new Dimension(0, 15)));

        JButton myBookingsBtn = UITheme.createButton(
                "My Bookings", UITheme.CARD_COLOR, UITheme.TEXT_COLOR
        );
        myBookingsBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        myBookingsBtn.setMaximumSize(new Dimension(280, 50));
        myBookingsBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.showPage(MainFrame.PAGE_MYBOOKINGS);
            }
        });
        add(myBookingsBtn);
    }
}