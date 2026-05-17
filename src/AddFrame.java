import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class AddFrame extends JFrame {

	private JPanel contentPane;
	private JTextField txtName;
	private JTextField txtLevel;
	private JTextField txtGiver;
	private JTextField txtLocation;
	private JTextField txtReward;
	private JTextField txtSpecialAttr;
	private JComboBox cbHeroType;
	private JLabel lblSpecialAttr;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddFrame frame = new AddFrame(null);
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
	public AddFrame(MainFrame mf) {
		setTitle("Add New Hero");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
		setBounds(100, 100, 500, 550);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel pnlHero = new JPanel();
		pnlHero.setBorder(new TitledBorder(new LineBorder(new Color(0, 0, 0)), "Hero Information", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		pnlHero.setBounds(20, 20, 440, 130);
		contentPane.add(pnlHero);
		pnlHero.setLayout(null);

		JLabel lblName = new JLabel("Hero Name:");
		lblName.setBounds(10, 30, 100, 14);
		pnlHero.add(lblName);

		txtName = new JTextField();
		txtName.setBounds(120, 27, 200, 20);
		pnlHero.add(txtName);
		txtName.setColumns(10);

		JLabel lblLevel = new JLabel("Initial Level:");
		lblLevel.setBounds(10, 65, 100, 14);
		pnlHero.add(lblLevel);

		txtLevel = new JTextField();
		txtLevel.setBounds(120, 62, 80, 20);
		pnlHero.add(txtLevel);
		txtLevel.setColumns(10);

		JLabel lblType = new JLabel("Hero Class:");
		lblType.setBounds(10, 100, 100, 14);
		pnlHero.add(lblType);

		cbHeroType = new JComboBox();
		cbHeroType.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(cbHeroType.getSelectedItem().toString().equals("Warrior"))
					lblSpecialAttr.setText("Physical Strenght");
				
				else{
					lblSpecialAttr.setText("Mana Ability");
				}
			}
		});
		cbHeroType.setModel(new DefaultComboBoxModel(new String[] {"Mage", "Warrior"}));
		cbHeroType.setBounds(120, 96, 120, 22);
		pnlHero.add(cbHeroType);

		JPanel pnlMission = new JPanel();
		pnlMission.setBorder(new TitledBorder(new LineBorder(new Color(0, 0, 0)), "Active Mission Details", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		pnlMission.setBounds(20, 160, 440, 140);
		contentPane.add(pnlMission);
		pnlMission.setLayout(null);

		JLabel lblGiver = new JLabel("Mission Giver:");
		lblGiver.setBounds(10, 30, 100, 14);
		pnlMission.add(lblGiver);

		txtGiver = new JTextField();
		txtGiver.setBounds(120, 27, 200, 20);
		pnlMission.add(txtGiver);

		JLabel lblLoc = new JLabel("Location:");
		lblLoc.setBounds(10, 65, 100, 14);
		pnlMission.add(lblLoc);

		txtLocation = new JTextField();
		txtLocation.setBounds(120, 62, 200, 20);
		pnlMission.add(txtLocation);

		JLabel lblReward = new JLabel("Reward Amount:");
		lblReward.setBounds(10, 100, 100, 14);
		pnlMission.add(lblReward);

		txtReward = new JTextField();
		txtReward.setBounds(120, 97, 80, 20);
		pnlMission.add(txtReward);

		JPanel pnlSpecial = new JPanel();
		pnlSpecial.setBorder(new TitledBorder(new LineBorder(new Color(0, 0, 0)), "Class Attributes", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		pnlSpecial.setBounds(20, 310, 440, 80);
		contentPane.add(pnlSpecial);
		pnlSpecial.setLayout(null);

		lblSpecialAttr = new JLabel("Mana Ability:"); 
		lblSpecialAttr.setBounds(10, 35, 120, 14);
		pnlSpecial.add(lblSpecialAttr);

		txtSpecialAttr = new JTextField();
		txtSpecialAttr.setBounds(130, 32, 100, 20);
		pnlSpecial.add(txtSpecialAttr);
		
		JLabel lblRes = new JLabel("");
		lblRes.setBounds(20, 400, 278, 13);
		contentPane.add(lblRes);

		JButton btnAdd = new JButton("ADD HERO");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
				String name = txtName.getText();
		        int level = Integer.parseInt(txtLevel.getText());
		        String type = cbHeroType.getSelectedItem().toString();
		        
		        String giver = txtGiver.getText();
		        String loc = txtLocation.getText();
		        double reward = Double.parseDouble(txtReward.getText());
		        Mission mission = new Mission(giver, loc, reward);
		        
		        int specialAttr = Integer.parseInt(txtSpecialAttr.getText());
		        if(type.equals("Mage")) {
		            Mage m = new Mage(name, level, mission, specialAttr);
		            if(HeroManagementSys.isHeroExists(m.getName()) == false) {
		            	HeroManagementSys.addHero(m);
		            	lblRes.setText("Hero added to the system!");
		            } else {
		            	lblRes.setText("This hero already exists.");
		            }
		        } else {
		            Warrior w = new Warrior(name, level, mission, specialAttr);
		            if(HeroManagementSys.isHeroExists(w.getName()) == false) {
		            	HeroManagementSys.addHero(w);
		            	lblRes.setText("Hero added to the system!");
		            } else {
		            	lblRes.setText("This hero already exists.");
		            }
		        }
		        
		        HeroManagementSys.uniqueMissions.add(mission);
			}catch(NumberFormatException ex) {
				lblRes.setText("Error: The values must be number!");
			}
		        txtName.setText("");
		        txtLevel.setText("");
		        txtGiver.setText("");
		        txtLocation.setText("");
		        txtReward.setText("");
		        txtSpecialAttr.setText("");
		        cbHeroType.setSelectedIndex(0);
			}
		});
		
		txtSpecialAttr.addKeyListener(new java.awt.event.KeyAdapter() {
		    public void keyPressed(java.awt.event.KeyEvent e) {
		        if(e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
		            btnAdd.doClick(); 
		        }
		    }
		});
		
		btnAdd.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnAdd.setBounds(70, 420, 150, 40);
		contentPane.add(btnAdd);

		JButton btnClear = new JButton("CLEAR");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtName.setText("");
		        txtLevel.setText("");
		        txtGiver.setText("");
		        txtLocation.setText("");
		        txtReward.setText("");
		        txtSpecialAttr.setText("");
		        cbHeroType.setSelectedIndex(0);
			}
		});
		btnClear.setBounds(250, 420, 150, 40);
		contentPane.add(btnClear);

		JButton btnBack = new JButton("BACK TO MAIN");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnBack.setBounds(160, 471, 150, 30);
		contentPane.add(btnBack);
	}
}