import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;

public class askName extends JFrame{
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField nameField;
	private JLabel lblNewLabel_1;
	static Audio bgm;
	static String username;
	static JLabel lblNewLabel;
	
//	TODO enemy health does not reset
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					askName frame = new askName();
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
	public askName() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Enter Name");
		setResizable(false);
		setBounds(100, 100, 700, 400);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(18, 18, 18));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblNewLabel = new JLabel("Username:");
		lblNewLabel.setFont(new Font("Nirmala UI", Font.BOLD, 15));
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBounds(415, 203, 75, 34);
		contentPane.add(lblNewLabel);
		
		nameField = new JTextField();
		nameField.setBounds(500, 213, 158, 20);	
		contentPane.add(nameField);
		nameField.setColumns(10);
		
		JButton confirmBtn = new JButton("Create Character");
		confirmBtn.setFocusPainted(false);
		confirmBtn.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		confirmBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				username = nameField.getText();
				String newUsername = username.replaceAll("\\s+", "");
				if(newUsername.isEmpty() || newUsername == "") {
					JOptionPane.showMessageDialog(lblNewLabel, "Name cannot be blank!", "Error!", JOptionPane.ERROR_MESSAGE);
					return;
				}else {
					JOptionPane.showMessageDialog(lblNewLabel, "Name registered!", "Congratulations!", JOptionPane.INFORMATION_MESSAGE);
					RPG_UI gameUI = new RPG_UI();
					dispose();
					gameUI.getUsername(newUsername);
					gameUI.showWindow();
					bgm.stop();
				}
				
				
				
			}
		});
		
		confirmBtn.setForeground(new Color(255, 255, 255));
		confirmBtn.setBackground(new Color(128, 128, 192));
		confirmBtn.setBounds(500, 254, 128, 23);
		contentPane.add(confirmBtn);
		
		lblNewLabel_1 = new JLabel("<html> <p style='text-align:center'>Welcome to <br>Age of Elementals! </p></html>");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Castellar", Font.BOLD, 28));
		lblNewLabel_1.setForeground(new Color(128, 128, 192));
		lblNewLabel_1.setBounds(177, 11, 342, 128);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("<html> <body style='text-align:justify;'>In a world where elemental powers emerges \r\nfrom the void and shaped the heaven and earth, \r\nwhere peace belongs, equality, righteousness, \r\nand where every living being coexists, lies \r\nin the continent of secrets or known as the \r\nContinent of Arcan.This land, forged by the \r\nancient powers and society where elements \r\n(Grass, Fire, Water, and Air) was equally \r\ndistributed among others, and is a home of \r\nmany untold adventures, experiences, and a \r\npower that transcends all the elements combined.</body></html>");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setBounds(10, 185, 301, 165);
		contentPane.add(lblNewLabel_2);
		
		JButton loadBtn = new JButton("Load Save");
		loadBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					BufferedReader br = new BufferedReader(new FileReader("saveFile.txt"));
					
					JOptionPane.showMessageDialog(lblNewLabel, "Save Loaded!", "Congratulations!", JOptionPane.INFORMATION_MESSAGE);
					RPG_UI gameUI = new RPG_UI();
					dispose();
					gameUI.loadGame(br);
					bgm.stop();
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}
		});
		loadBtn.setForeground(Color.WHITE);
		loadBtn.setFont(new Font("Tahoma", Font.BOLD, 10));
		loadBtn.setBackground(new Color(128, 128, 192));
		loadBtn.setBounds(500, 303, 128, 23);
		contentPane.add(loadBtn);
		
		bgm = AudioManager.audio.get(Audio.Id.CHARACTER_CREATION_BGM);
		//Remove to play audio
		bgm.play();
		bgm.loop();
	} 
}
