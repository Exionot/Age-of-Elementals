import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JList;
import javax.swing.AbstractListModel;
import javax.swing.ListSelectionModel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.FlowLayout;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JSeparator;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class InventoryUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private final JSeparator separator_1 = new JSeparator();
	static JButton row1_name;
	static JLabel row1_num;
	static JButton row2_name;
	static JLabel row2_num;
	static JButton row3_name;
	static JLabel row3_num;
	static JButton row4_name;
	static JLabel row4_num;
	static JButton row5_name;
	static JLabel row5_num;
	static JButton row6_name;
	static JLabel row6_num;
	static JButton row7_name;
	static JLabel row7_num;
	static JButton row8_name;
	static JLabel row8_num;
	static JLabel itemImage;
	static JLabel itemName;
	static JTextArea itemDescription;
	static JTextArea itemOverview;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InventoryUI frame = new InventoryUI();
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
	public InventoryUI() {
		setAlwaysOnTop(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Inventory");
		setResizable(false);
		setBounds(100, 100, 500, 456);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(18, 18, 18));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("INVENTORY");
		lblNewLabel.setFont(new Font("Serif", Font.BOLD, 30));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBounds(10, 11, 284, 38);
		contentPane.add(lblNewLabel);

		JSeparator separator = new JSeparator();
		separator.setBounds(0, 56, 313, 18);
		contentPane.add(separator);

		JButton useButton = new JButton("New button");
		useButton.setBounds(10, 374, 89, 36);
		contentPane.add(useButton);

		JButton closeButton = new JButton("New button");
		closeButton.setBounds(205, 374, 89, 36);
		contentPane.add(closeButton);

		JButton discardItemButton = new JButton("New button");
		discardItemButton.setBounds(108, 374, 89, 36);
		contentPane.add(discardItemButton);
		separator_1.setBounds(0, 330, 313, 31);
		contentPane.add(separator_1);

		JButton prevPage = new JButton("<<");
		prevPage.setBounds(80, 340, 49, 23);
		contentPane.add(prevPage);

		JButton nextPage = new JButton(">>");
		nextPage.setBounds(176, 340, 49, 23);
		contentPane.add(nextPage);

		row1_name = new JButton("SWORD");
		row1_name.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		row1_name.setForeground(new Color(255, 255, 255));
		row1_name.setBackground(new Color(18, 18, 18));
		row1_name.setBounds(0, 71, 265, 31);
		contentPane.add(row1_name);

		row1_num = new JLabel("1X");
		row1_num.setFont(new Font("Tahoma", Font.BOLD, 12));
		row1_num.setForeground(new Color(255, 255, 255));
		row1_num.setHorizontalAlignment(SwingConstants.CENTER);
		row1_num.setBounds(264, 71, 40, 31);
		contentPane.add(row1_num);

		row2_name = new JButton("SWORD");
		row2_name.setForeground(Color.WHITE);
		row2_name.setBackground(new Color(18, 18, 18));
		row2_name.setBounds(0, 102, 265, 31);
		contentPane.add(row2_name);

		row2_num = new JLabel("1X");
		row2_num.setHorizontalAlignment(SwingConstants.CENTER);
		row2_num.setForeground(Color.WHITE);
		row2_num.setFont(new Font("Tahoma", Font.BOLD, 12));
		row2_num.setBounds(264, 102, 40, 31);
		contentPane.add(row2_num);

		row3_name = new JButton("SWORD");
		row3_name.setForeground(Color.WHITE);
		row3_name.setBackground(new Color(18, 18, 18));
		row3_name.setBounds(0, 133, 265, 31);
		contentPane.add(row3_name);

		row3_num = new JLabel("1X");
		row3_num.setHorizontalAlignment(SwingConstants.CENTER);
		row3_num.setForeground(Color.WHITE);
		row3_num.setFont(new Font("Tahoma", Font.BOLD, 12));
		row3_num.setBounds(264, 133, 40, 31);
		contentPane.add(row3_num);

		row4_name = new JButton("SWORD");
		row4_name.setForeground(Color.WHITE);
		row4_name.setBackground(new Color(18, 18, 18));
		row4_name.setBounds(0, 164, 265, 31);
		contentPane.add(row4_name);

		row4_num = new JLabel("1X");
		row4_num.setHorizontalAlignment(SwingConstants.CENTER);
		row4_num.setForeground(Color.WHITE);
		row4_num.setFont(new Font("Tahoma", Font.BOLD, 12));
		row4_num.setBounds(264, 164, 40, 31);
		contentPane.add(row4_num);

		row5_name = new JButton("SWORD");
		row5_name.setForeground(Color.WHITE);
		row5_name.setBackground(new Color(18, 18, 18));
		row5_name.setBounds(0, 195, 265, 31);
		contentPane.add(row5_name);

		row5_num = new JLabel("1X");
		row5_num.setHorizontalAlignment(SwingConstants.CENTER);
		row5_num.setForeground(Color.WHITE);
		row5_num.setFont(new Font("Tahoma", Font.BOLD, 12));
		row5_num.setBounds(264, 195, 40, 31);
		contentPane.add(row5_num);

		row6_name = new JButton("SWORD");
		row6_name.setForeground(Color.WHITE);
		row6_name.setBackground(new Color(18, 18, 18));
		row6_name.setBounds(0, 226, 265, 31);
		contentPane.add(row6_name);

		row6_num = new JLabel("1X");
		row6_num.setHorizontalAlignment(SwingConstants.CENTER);
		row6_num.setForeground(Color.WHITE);
		row6_num.setFont(new Font("Tahoma", Font.BOLD, 12));
		row6_num.setBounds(264, 226, 40, 31);
		contentPane.add(row6_num);

		row7_name = new JButton("SWORD");
		row7_name.setForeground(Color.WHITE);
		row7_name.setBackground(new Color(18, 18, 18));
		row7_name.setBounds(0, 257, 265, 31);
		contentPane.add(row7_name);

		row7_num = new JLabel("1X");
		row7_num.setHorizontalAlignment(SwingConstants.CENTER);
		row7_num.setForeground(Color.WHITE);
		row7_num.setFont(new Font("Tahoma", Font.BOLD, 12));
		row7_num.setBounds(264, 257, 40, 31);
		contentPane.add(row7_num);

		row8_name = new JButton("SWORD");
		row8_name.setForeground(Color.WHITE);
		row8_name.setBackground(new Color(18, 18, 18));
		row8_name.setBounds(0, 288, 265, 31);
		contentPane.add(row8_name);

		row8_num = new JLabel("1X");
		row8_num.setHorizontalAlignment(SwingConstants.CENTER);
		row8_num.setForeground(Color.WHITE);
		row8_num.setFont(new Font("Tahoma", Font.BOLD, 12));
		row8_num.setBounds(264, 288, 40, 31);
		contentPane.add(row8_num);

		JSeparator separator_2 = new JSeparator();
		separator_2.setOrientation(SwingConstants.VERTICAL);
		separator_2.setBounds(312, 0, 13, 417);
		contentPane.add(separator_2);

		 itemImage = new JLabel("");
		itemImage.setBounds(337, 60, 126, 126);
		contentPane.add(itemImage);

		 itemName = new JLabel("New label");
		itemName.setForeground(new Color(255, 255, 255));
		itemName.setBounds(335, 203, 128, 14);
		contentPane.add(itemName);

		 itemDescription = new JTextArea();
		itemDescription.setForeground(new Color(255, 255, 255));
		itemDescription.setText("text test");
		itemDescription.setBackground(new Color(18, 18, 18));
		itemDescription.setBounds(335, 229, 126, 90);
		contentPane.add(itemDescription);

		 itemOverview = new JTextArea();
		itemOverview.setText("+5 Brain Damage\r\n- 99 Wisdom\r\n");
		itemOverview.setForeground(new Color(255, 255, 255));
		itemOverview.setBackground(new Color(18, 18, 18));
		itemOverview.setBounds(335, 330, 126, 64);
		contentPane.add(itemOverview);
	}
}
