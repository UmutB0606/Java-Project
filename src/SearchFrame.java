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
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class SearchFrame extends JFrame {

	private JPanel contentPane;
	private JTextField txtSearchName;
	private JTextArea taSearchResult;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SearchFrame frame = new SearchFrame();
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
	public SearchFrame() {
		setTitle("Search and Delete Hero");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
		setBounds(100, 100, 550, 450);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel pnlSearch = new JPanel();
		pnlSearch.setBorder(new TitledBorder(new LineBorder(new Color(0, 0, 0)), "Hero Lookup", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		pnlSearch.setBounds(20, 20, 490, 100);
		contentPane.add(pnlSearch);
		pnlSearch.setLayout(null);

		JLabel lblName = new JLabel("Enter Hero Name:");
		lblName.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblName.setBounds(20, 30, 130, 14);
		pnlSearch.add(lblName);

		txtSearchName = new JTextField();
		txtSearchName.setBounds(150, 28, 200, 20);
		pnlSearch.add(txtSearchName);
		txtSearchName.setColumns(10);

		JButton btnSearch = new JButton("SEARCH");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String name = txtSearchName.getText();
		        Hero h = HeroManagementSys.searchHero(name);
		        if(h != null) {
		            taSearchResult.setText(h.toString());
		        } else {
		            taSearchResult.setText("Hero not found: " + name);
		        }
			}
		});
		btnSearch.setBounds(150, 59, 90, 30);
		pnlSearch.add(btnSearch);

		JButton btnDelete = new JButton("DELETE");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String name = txtSearchName.getText();
		        Hero deleted = HeroManagementSys.deleteHero(name);
		        if(deleted != null) {
		            taSearchResult.setText("Successfully deleted: " + name);
		        } else {
		            taSearchResult.setText("Could not find hero to delete.");
		        }
			}
		});
		btnDelete.setForeground(Color.RED);
		btnDelete.setBounds(260, 59, 90, 30);
		pnlSearch.add(btnDelete);

		JLabel lblResult = new JLabel("Hero Record / System Feedback:");
		lblResult.setBounds(20, 131, 250, 14);
		contentPane.add(lblResult);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 150, 490, 200);
		contentPane.add(scrollPane);

		taSearchResult = new JTextArea();
		taSearchResult.setFont(new Font("Monospaced", Font.PLAIN, 12));
		taSearchResult.setEditable(false);
		scrollPane.setViewportView(taSearchResult);

		JButton btnClear = new JButton("CLEAR RESULTS");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				taSearchResult.setText("");
			}
		});
		btnClear.setBounds(20, 361, 150, 30);
		contentPane.add(btnClear);

		JButton btnClose = new JButton("CLOSE");
		btnClose.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnClose.setBounds(410, 361, 100, 30);
		contentPane.add(btnClose);
	}
}