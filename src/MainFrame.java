import java.awt.EventQueue;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;



public class MainFrame extends JFrame {

    private JPanel contentPane;
    private JTextArea taDisplay;
    private JLabel lblPhotoPlaceholder;
    
    private ImageIcon warriorIcon = new ImageIcon("images/warrior.png");
    private ImageIcon mageIcon = new ImageIcon("images/mage.png");
    
    private ImageIcon scaleImage(ImageIcon icon, int w, int h) {
        java.awt.Image img = icon.getImage();
        java.awt.Image scaled = img.getScaledInstance(w, h, java.awt.Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }
    
    AddFrame addFrame = new AddFrame(this);
    SearchFrame searchFrame = new SearchFrame();
    MissionFrame missionFrame = new MissionFrame();

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    MainFrame frame = new MainFrame();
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
    public MainFrame() {
        setTitle("Hero Management System - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1100, 600);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 1100, 600);
        contentPane.add(panel);
        panel.setLayout(null);

        JPanel photoPanel = new JPanel();
        photoPanel.setBorder(new TitledBorder(new LineBorder(new Color(0, 0, 0), 2), "Hero Image", TitledBorder.LEADING, TitledBorder.TOP, null, null));
        photoPanel.setBounds(30, 30, 260, 280);
        panel.add(photoPanel);
        photoPanel.setLayout(null);
        
        JLabel lblPhotoPlaceholder = new JLabel("No Image Loaded");
        lblPhotoPlaceholder.setHorizontalAlignment(SwingConstants.CENTER);
        lblPhotoPlaceholder.setFont(new Font("Tahoma", Font.ITALIC, 12));
        lblPhotoPlaceholder.setBounds(10, 20, 240, 250);
        photoPanel.add(lblPhotoPlaceholder);
        
        JLabel lblFilter = new JLabel("Filter by Class:");
        lblFilter.setBounds(320, 520, 100, 25);
        panel.add(lblFilter);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(320, 30, 730, 420);
        panel.add(scrollPane);
        
        taDisplay = new JTextArea();
        taDisplay.setFont(new Font("Monospaced", Font.PLAIN, 13));
        taDisplay.setEditable(false);
        scrollPane.setViewportView(taDisplay);

        JButton btnAdd = new JButton("ADD NEW HERO");
        btnAdd.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addFrame.setVisible(true);
            }
        });
        btnAdd.setBounds(30, 330, 260, 45);
        panel.add(btnAdd);

        JButton btnSearch = new JButton("SEARCH / DELETE HERO");
        btnSearch.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchFrame.setVisible(true);
            }
        });
        btnSearch.setBounds(30, 390, 260, 45);
        panel.add(btnSearch);

        JButton btnMissions = new JButton("VIEW ALL MISSIONS");
        btnMissions.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnMissions.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                missionFrame.setVisible(true);
            }
        });
        btnMissions.setBounds(30, 450, 260, 45);
        panel.add(btnMissions);

        JButton btnDisplayAll = new JButton("DISPLAY ALL HEROES");
        btnDisplayAll.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String out = HeroManagementSys.displayHeroes();
                if(out.isEmpty()) {
                    taDisplay.setText("The hero list is empty, fill it first.");
                } else {
                    taDisplay.setText(out);
                }
            }
        });
        btnDisplayAll.setBounds(320, 470, 230, 40);
        panel.add(btnDisplayAll);

        JButton btnTotalRewards = new JButton("CALC TOTAL REWARDS");
        btnTotalRewards.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                double total = HeroManagementSys.calculateTotalMissionRewards();
                taDisplay.setText("Total Cumulative Mission Rewards: " + String.format("%.2f", total) + " Gold");
            }
        });
        btnTotalRewards.setBounds(570, 470, 230, 40);
        panel.add(btnTotalRewards);

        JButton btnClear = new JButton("CLEAR LOG");
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                taDisplay.setText("");
            }
        });
        btnClear.setBounds(820, 470, 230, 40);
        panel.add(btnClear);
        
        JComboBox comboBox = new JComboBox();
        comboBox.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if(comboBox.getSelectedItem().toString().equals("Warrior")) {
        			String result = HeroManagementSys.getHeroesByType("Warrior");
        	        taDisplay.setText(result);
                    lblPhotoPlaceholder.setIcon(scaleImage(warriorIcon, 240, 250));
                    lblPhotoPlaceholder.setText("");
        	        
        		}else {
        			String result = HeroManagementSys.getHeroesByType("Mage");
        	        taDisplay.setText(result);
        	        lblPhotoPlaceholder.setIcon(scaleImage(mageIcon, 240, 250));
        	        lblPhotoPlaceholder.setText("");
        		}
        	}
        });
        comboBox.setModel(new DefaultComboBoxModel(new String[] {"Warrior", "Mage"}));
        comboBox.setSelectedIndex(0);
        comboBox.setBounds(413, 519, 137, 26);
        panel.add(comboBox);
    }
}