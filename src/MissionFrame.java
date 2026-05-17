import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MissionFrame extends JFrame {

    private JPanel contentPane;
    private JTextArea taMissions;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    MissionFrame frame = new MissionFrame();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public MissionFrame() {
        setTitle("Mission Log");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 600, 450);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("AVAILABLE MISSIONS");
        lblTitle.setBounds(10, 11, 564, 25);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        contentPane.add(lblTitle);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 47, 544, 280);
        scrollPane.setViewportBorder(new LineBorder(new Color(0, 0, 0)));
        contentPane.add(scrollPane);

        taMissions = new JTextArea();
        taMissions.setFont(new Font("Monospaced", Font.PLAIN, 13));
        taMissions.setEditable(false);
        scrollPane.setViewportView(taMissions);
        
        JLabel lblMissionCount = new JLabel("Unique Missions Total: ");
        lblMissionCount.setBounds(20, 327, 250, 14);
        lblMissionCount.setFont(new Font("Tahoma", Font.ITALIC, 11));
        contentPane.add(lblMissionCount);

        JButton btnDisplay = new JButton("DISPLAY MISSIONS");
        btnDisplay.setBounds(20, 345, 180, 40);
        btnDisplay.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		String out = "";
                for(Mission m : HeroManagementSys.uniqueMissions) {
                    out += m.toString() + "\n";
                }
                taMissions.setText(out);
                lblMissionCount.setText("Unique Missions Total: " + HeroManagementSys.uniqueMissions.size());
            
        	}
        });
        btnDisplay.setFont(new Font("Tahoma", Font.BOLD, 12));
        contentPane.add(btnDisplay);

        JButton btnClear = new JButton("CLEAR VIEW");
        btnClear.setBounds(210, 345, 150, 40);
        btnClear.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		taMissions.setText("");
        	}
        });
        btnClear.setFont(new Font("Tahoma", Font.BOLD, 12));
        contentPane.add(btnClear);

        JButton btnClose = new JButton("CLOSE");
        btnClose.setBounds(464, 345, 100, 40);
        btnClose.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		dispose();
        	}
        });
        btnClose.setFont(new Font("Tahoma", Font.BOLD, 12));
        contentPane.add(btnClose);
        
        
    }
}