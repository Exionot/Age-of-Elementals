import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import java.awt.Color;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;
import javax.swing.Timer;
import javax.swing.JLabel;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Image;
import java.util.ArrayList;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.JScrollPane;
import javax.swing.JScrollBar;
import javax.swing.ScrollPaneConstants;
import javax.swing.BoxLayout;
import java.awt.Rectangle;
import javax.swing.border.LineBorder;


public class RPG_UI extends JFrame {

	private static final long serialVersionUID = 1L;
	
	//JFrame
	static JPanel contentPane;
	static JLabel playerName;
	static JLabel playerGold;
	static JLabel playerHealth;
	static JLabel playerMana;
	static JProgressBar playerManaBar;
	static JProgressBar playerLvlBar;
	static JLabel enemyName;
	static JLabel enemyHealth;
	static JLabel playerLevel;
	static JLabel npcImage;
	static JLabel enemyImage;
	static JLabel backgroundImg;
	static JButton statInventoryButton;
	static JButton statSkillButton;
	static JButton statSaveButton;
	static JButton button1;
	static JButton button2;
	static JButton button3;
	static JButton button4;
	static JPanel textPanel;
	static JTextArea output;
	static JLabel nameBox;
	static JProgressBar playerHealthBar, enemyHealthBar;
	private final JSeparator separator = new JSeparator();
	private static JPanel buttonPanel;
	private static JPanel statPanel;
	private static JPanel playerPanel;
	private static JPanel leftMainPanel;
	private static JPanel rightMainPanel;
	private static JPanel enemyPanel;
	private JSeparator separator_2;
	static int[] bgSize;
	static int[] npcBoxSize;
	static uiName currentUi;
	
	//Inventory
	private static JPanel leftInventoryPanel;
	private static JPanel rightInventoryPanel;
	private JPanel inventoryItemPanel;
	private JPanel inventoryButtonPanel;
	private JButton inventoryPrevButton;
	private JButton inventoryNextButton;
	static private JButton item1Button;
	static private JLabel item1Amount;
	static private JButton item2Button;
	static private JLabel item2Amount;
	static private JButton item3Button;
	static private JLabel item3Amount;
	static private JButton item4Button;
	static private JLabel item4Amount;
	static private JButton item5Button;
	static private JLabel item5Amount;
	static private JButton item6Button;
	static private JLabel item6Amount;
	static private JButton item7Button;
	static private JLabel item7Amount;
	static private JButton item8Button;
	static private JLabel item8Amount;
	static JLabel itemImage;
	static JLabel inventoryItemName;
	static JTextArea inventoryItemInfo;
	static JButton inventoryUseButton;
	static JButton inventoryDiscardButton;
	 
	//QUEST PANEL
	static JPanel leftQuestPanel;
	static JButton inventoryExitButton;
	static private JButton questButton1;
	static private JButton questButton2;
	static private JButton questButton3;
	static private JButton questButton4;
	static private JButton questButton5;
	static private JButton questButton6;
	static private JButton questButton7;
	static private JButton questPrevButton;
	static private JButton questNextButton;
	static private JPanel rightQuestPanel;
	static private JTextArea questDescription;
	static private JButton questExitButton;
	
	//SHOP PANEL
	static JLabel shopItemImage;
	static JLabel shopItemName;
	static JTextArea shopItemDescription;
	static JButton shopBuyButton;
	static private JPanel leftShopPanel;
	static private JLabel shopItemPrice1;
	static private JLabel shopItemPrice2;
	static private JLabel shopItemPrice3;
	static private JButton shopItemButton4;
	static private JButton shopItemButton5;
	static private JButton shopItemButton6;
	static private JLabel shopItemPrice4;
	static private JLabel shopItemPrice5;
	static private JLabel shopItemPrice6;
	static private JButton shopPrevButton;
	static private JButton shopNextButton;
	static private JLabel shopLabel;
	static private JButton shopItemButton1;
	static private JButton shopItemButton2;
	static private JButton shopItemButton3;
	static private JButton shopExitButton;
	static private JPanel rightShopPanel;
	static JLabel shopCurrentGold;
	static private JPanel dungeonButtonPanel;
	static private JButton dungeonButton3;
	static private JButton dungeonButton4;
	static private JButton dungeonButton1;
	static private JButton dungeonButton2;
	static private JButton dungeonInventoryButton;
	static private JButton dungeonSkillButton;
	
	//SKILL PANEL
	static JPanel leftSkillPanel;
	static JButton skillExitButton;
	static JLabel skillNameLabel;
	static JButton skillMainButton;
	static JTextArea skillDescription;
	static JButton skillUnlockButton;
	static private JButton skillSub1Button1;
	static private JButton skillSub2Button1;
	static private JButton skillSub1Button2;
	static private JButton skillSub2Button2;
	static private JButton skillSub1Button3;
	static private JButton skillSub2Button3;
	static private JButton skillSub1Button4;
	static private JButton skillSub2Button4;
	static private JPanel rightSkillPanel;
	static private JLabel skillImage;
	static private JLabel skillName;
	static private JLabel skillPoints;
	
	//Dialogue variables
	static String username;
	static String dialogues;
	static String text;
	static int i = 0;
	static int dialougeNum = 0;
	static Dialogue dialogue;
	
	//Game Variables
	static boolean demoMode = false;
	static boolean debugMode = true;
	static boolean firstEncounter, secondEncounter;
	static ChosenPath path;
	static Location.Id currentLocation;
	static SubLocation.Id currentSubLocation;
	static Shop.Id currentShop;
	static PlayerPosition position;
	static String playerChoice;
	static Player player = new Player("", 0, 0, 0, 0, 0, 0, null, "");
	static Enemy activeEnemy;
	static Battle battle;
	static Dungeon dungeon;
	static int inventoryPage = 1;
	static int questPage = 1;
	static int shopPage = 1;
	static Item previewItem;
	static int previewNum;
	static boolean inSubLocation;
	static Skill previewSkill;
	
	static WeaponManager allWeapons = new WeaponManager();
	static EnemyManager allEnemies = new EnemyManager();
	static NpcManager allNpc = new NpcManager();
	static AreaManager allArea = new AreaManager();
	static LocationManager allLocation = new LocationManager();
	static ItemManager allItem = new ItemManager();
	static AudioManager allAudio = new AudioManager();
	static boolean inBattle = false;
	static boolean inDungeon = false;
	
	//Audio Variables
	static Audio click = new Audio("resource/audio/click.wav");
	static float uiVol = 5;
	
	//Debug Stuff
	static int x = 0;
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() { 	
				try {
					RPG_UI frame = new RPG_UI();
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
	
	public void getUsername(String username) {
		this.username = username;
	}
	
	public RPG_UI() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Age of Elementals");
		setResizable(false);
		setBounds(100, 100, 640, 480);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(18, 18, 18));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setLocationRelativeTo(null);

		setContentPane(contentPane);
		contentPane.setLayout(null);
		separator.setOrientation(SwingConstants.VERTICAL);
		separator.setBounds(336, 0, 27, 441);
		contentPane.add(separator);
		
		rightMainPanel = new JPanel();
		rightMainPanel.setBackground(new Color(18, 18, 18));
		rightMainPanel.setBounds(348, 11, 266, 419);
		contentPane.add(rightMainPanel);
		rightMainPanel.setLayout(null);
		
		buttonPanel = new JPanel();
		buttonPanel.setBackground(new Color(18, 18, 18));
		buttonPanel.setBounds(10, 286, 246, 122);
		rightMainPanel.add(buttonPanel);
		buttonPanel.setLayout(null);
		
		button3 = new JButton("btn3");
		button3.setBounds(10, 67, 105, 45);
		buttonPanel.add(button3);
		button3.setForeground(new Color(255, 255, 255));
		button3.setBackground(new Color(128, 128, 192));
		button3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playerChoice = "c3";
				playerAction();
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
			}
		});
		button3.setFocusable(false);
		
		button4 = new JButton("btn4");
		button4.setBounds(131, 67, 105, 45);
		buttonPanel.add(button4);
		button4.setBackground(new Color(128, 128, 192));
		button4.setForeground(new Color(255, 255, 255));
		button4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playerChoice = "c4";
				playerAction();
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol	);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
			}
		});
		button4.setFocusable(false);
		
		button1 = new JButton("btn1");
		button1.setBounds(10, 11, 105, 45);
		buttonPanel.add(button1);
		button1.setForeground(new Color(255, 255, 255));
		button1.setBackground(new Color(128, 128, 192));
		button1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playerChoice = "c1";
				playerAction();
				System.out.println(position);
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
			}
		});
		button1.setFocusable(false);
		
		button2 = new JButton("btn2");
		button2.setBounds(131, 11, 105, 45);
		buttonPanel.add(button2);
		button2.setForeground(new Color(255, 255, 255));
		button2.setBackground(new Color(128, 128, 192));
		button2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playerChoice = "c2";
				playerAction();
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
			}
		});
		button2.setFocusable(false);
		
		statPanel = new JPanel();
		statPanel.setBackground(new Color(25, 25, 25));
		statPanel.setBounds(10, 86, 246, 136);
		rightMainPanel.add(statPanel);
		statPanel.setLayout(null);
		
		playerHealth = new JLabel("hp");
		playerHealth.setBounds(10, 36, 226, 14);
		statPanel.add(playerHealth);
		playerHealth.setForeground(Color.WHITE);
		playerHealth.setBackground(Color.WHITE);
		
		playerLevel = new JLabel("level");
		playerLevel.setBounds(10, 77, 226, 14);
		statPanel.add(playerLevel);
		playerLevel.setForeground(Color.WHITE);
		playerLevel.setBackground(Color.WHITE);
		
		playerMana = new JLabel("mana");
		playerMana.setBounds(10, 57, 226, 14);
		statPanel.add(playerMana);
		playerMana.setForeground(Color.WHITE);
		playerMana.setBackground(Color.WHITE);
		
		playerHealthBar = new JProgressBar();
		playerHealthBar.setBounds(54, 36, 182, 14);
		statPanel.add(playerHealthBar);
		playerHealthBar.setBackground(new Color(21, 21, 21));
		playerHealthBar.setStringPainted(true);
		playerHealthBar.setForeground(new Color(255, 0, 0));
		
		playerManaBar = new JProgressBar();
		playerManaBar.setBounds(54, 57, 182, 14);
		statPanel.add(playerManaBar);
		playerManaBar.setStringPainted(true);
		playerManaBar.setForeground(new Color(0, 128, 192));
		playerManaBar.setBackground(new Color(21, 21, 21));
		
		playerLvlBar = new JProgressBar();
		playerLvlBar.setBounds(54, 77, 182, 14);
		statPanel.add(playerLvlBar);
		playerLvlBar.setStringPainted(true);
		playerLvlBar.setForeground(new Color(128, 255, 128));
		playerLvlBar.setBackground(new Color(21, 21, 21));
		
		statInventoryButton = new JButton("Inv");
		statInventoryButton.setBackground(new Color(128, 128, 192));
		statInventoryButton.setForeground(new Color(255, 255, 255));
		statInventoryButton.setFocusable(false);
		statInventoryButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				openBag();
				AudioManager.audio.get(Audio.Id.BAG_OPEN).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.BAG_OPEN).play();
			}
		});
		statInventoryButton.setBounds(10, 102, 70, 23);
		statPanel.add(statInventoryButton);
		
		statSkillButton =new JButton("Skill");
		statSkillButton.setBackground(new Color(128, 128, 192));
		statSkillButton.setForeground(new Color(255, 255, 255));
		statSkillButton.setFocusable(false);
		statSkillButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				changeUi(uiName.SKILLS_UI);
			}
		});
		statSkillButton.setBounds(89, 102, 70, 23);
		statPanel.add(statSkillButton);
		
		statSaveButton = new JButton("Save");
		statSaveButton.setForeground(new Color(255, 255, 255));
		statSaveButton.setBackground(new Color(128, 128, 192));
		statSaveButton.setFocusable(false);
		statSaveButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				saveGame();
				
			}
		});
		statSaveButton.setBounds(166, 102, 70, 23);
		statPanel.add(statSaveButton);
		
		playerGold = new JLabel("gold");
		playerGold.setForeground(Color.WHITE);
		playerGold.setBackground(Color.WHITE);
		playerGold.setBounds(10, 11, 70, 14);
		statPanel.add(playerGold);
		
		playerPanel = new JPanel();
		playerPanel.setBackground(new Color(25, 25, 25));
		playerPanel.setBounds(10, 11, 194, 45);
		rightMainPanel.add(playerPanel);
		playerPanel.setLayout(null);
		
		JLabel playerImg = new JLabel("");
		playerImg.setBounds(0, 0, 46, 45);
		playerPanel.add(playerImg);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setOrientation(SwingConstants.VERTICAL);
		separator_1.setBounds(48, 0, 30, 45);
		playerPanel.add(separator_1);
		
		playerName = new JLabel("hero name");
		playerName.setBounds(56, 0, 128, 45);
		playerPanel.add(playerName);
		playerName.setForeground(new Color(255, 255, 255));
		playerName.setBackground(new Color(255, 255, 255));
		
		dungeonButtonPanel = new JPanel();
		dungeonButtonPanel.setLayout(null);
		dungeonButtonPanel.setBackground(new Color(18, 18, 18));
		dungeonButtonPanel.setBounds(10, 233, 246, 175);
		rightMainPanel.add(dungeonButtonPanel);
		
		dungeonButton3 = new JButton("btn3");
		dungeonButton3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playerChoice = "c3";
				playerAction();
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
			}
		});
		dungeonButton3.setBorderPainted(false);
		dungeonButton3.setForeground(Color.WHITE);
		dungeonButton3.setFocusable(false);
		dungeonButton3.setBackground(new Color(128, 128, 192));
		dungeonButton3.setBounds(10, 107, 226, 23);
		dungeonButtonPanel.add(dungeonButton3);
		
		dungeonButton4 = new JButton("btn4");
		dungeonButton4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playerChoice = "c4";
				playerAction();
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
			}
		});
		dungeonButton4.setBorderPainted(false);
		dungeonButton4.setForeground(Color.WHITE);
		dungeonButton4.setFocusable(false);
		dungeonButton4.setBackground(new Color(128, 128, 192));
		dungeonButton4.setBounds(10, 141, 226, 23);
		dungeonButtonPanel.add(dungeonButton4);
		
		dungeonButton1 = new JButton("btn1");
		dungeonButton1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playerChoice = "c1";
				playerAction();
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
			}
		});
		dungeonButton1.setBorderPainted(false);
		dungeonButton1.setForeground(Color.WHITE);
		dungeonButton1.setFocusable(false);
		dungeonButton1.setBackground(new Color(128, 128, 192));
		dungeonButton1.setBounds(10, 39, 226, 23);
		dungeonButtonPanel.add(dungeonButton1);
		
		dungeonButton2 = new JButton("btn2");
		dungeonButton2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playerChoice = "c2";
				playerAction();
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
			}
		});
		dungeonButton2.setBorderPainted(false);
		dungeonButton2.setForeground(Color.WHITE);
		dungeonButton2.setFocusable(false);
		dungeonButton2.setBackground(new Color(128, 128, 192));
		dungeonButton2.setBounds(10, 73, 226, 23);
		dungeonButtonPanel.add(dungeonButton2);
		
		dungeonInventoryButton = new JButton("INV");
		dungeonInventoryButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				openBag();
				AudioManager.audio.get(Audio.Id.BAG_OPEN).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.BAG_OPEN).play();
			}
		});
		dungeonInventoryButton.setForeground(Color.WHITE);
		dungeonInventoryButton.setFocusable(false);
		dungeonInventoryButton.setBorderPainted(false);
		dungeonInventoryButton.setBackground(new Color(128, 128, 192));
		dungeonInventoryButton.setBounds(10, 5, 70, 23);
		dungeonButtonPanel.add(dungeonInventoryButton);
		
		dungeonSkillButton = new JButton("SKILL");
		dungeonSkillButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				changeUi(uiName.SKILLS_UI);
			}
		});
		dungeonSkillButton.setForeground(Color.WHITE);
		dungeonSkillButton.setFocusable(false);
		dungeonSkillButton.setBorderPainted(false);
		dungeonSkillButton.setBackground(new Color(128, 128, 192));
		dungeonSkillButton.setBounds(166, 5, 70, 23);
		dungeonButtonPanel.add(dungeonSkillButton);
		
		leftSkillPanel = new JPanel();
		leftSkillPanel.setOpaque(false);
		leftSkillPanel.setBounds(10, 11, 317, 419);
		contentPane.add(leftSkillPanel);
		leftSkillPanel.setLayout(null);
		
		skillExitButton = new JButton("X");
		skillExitButton.setForeground(Color.WHITE);
		skillExitButton.setFont(new Font("Castellar", Font.BOLD, 12));
		skillExitButton.setFocusable(false);
		skillExitButton.setBackground(new Color(255, 128, 128));
		skillExitButton.setBounds(0, 0, 50, 25);
		leftSkillPanel.add(skillExitButton);
		skillExitButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				if (inDungeon) {
					changeUi(uiName.DUNGEON_UI);
				}else {
					changeUi(uiName.MAIN_UI);
				}
			}
		});
		
		skillNameLabel = new JLabel("SKILL");
		skillNameLabel.setFont(new Font("Castellar", Font.BOLD, 22));
		skillNameLabel.setForeground(new Color(255, 255, 255));
		skillNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
		skillNameLabel.setBounds(10, 5, 297, 40);
		leftSkillPanel.add(skillNameLabel);
		
		skillMainButton = new JButton("");
		skillMainButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				previewSkill(Skill.ID.BASE_SKILL);
			}
		});
		skillMainButton.setContentAreaFilled(false);
		skillMainButton.setOpaque(false);
		skillMainButton.setBorder(new LineBorder(new Color(255, 255, 255), 2, true));
		skillMainButton.setFocusable(false);
		skillMainButton.setFocusPainted(false);
		skillMainButton.setBounds(133, 56, 60, 60);
		leftSkillPanel.add(skillMainButton);
		
		skillSub1Button1 = new JButton("");
		skillSub1Button1.setOpaque(false);
		skillSub1Button1.setFocusable(false);
		skillSub1Button1.setFocusPainted(false);
		skillSub1Button1.setContentAreaFilled(false);
		skillSub1Button1.setBorder(new LineBorder(new Color(255, 255, 255), 2, true));
		skillSub1Button1.setBounds(63, 126, 60, 60);
		leftSkillPanel.add(skillSub1Button1);
		skillSub1Button1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				switch (player.weapon.weaponClass) {
				case SWORDSMAN:
					previewSkill(Skill.ID.SHARPNESS);
					break;
				case LANCER:
					previewSkill(Skill.ID.SHARPNESS);
					break;
				case ARCHER:
					previewSkill(Skill.ID.SHARPNESS);
					break;
				case MAGE:
					previewSkill(Skill.ID.SHARPNESS);
					break;
				}
			}
		});
		
		skillSub2Button1 = new JButton("");
		skillSub2Button1.setOpaque(false);
		skillSub2Button1.setFocusable(false);
		skillSub2Button1.setFocusPainted(false);
		skillSub2Button1.setContentAreaFilled(false);
		skillSub2Button1.setBorder(new LineBorder(new Color(255, 255, 255), 2, true));
		skillSub2Button1.setBounds(200, 126, 60, 60);
		leftSkillPanel.add(skillSub2Button1);
		skillSub2Button1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				switch (player.weapon.weaponClass) {
				case SWORDSMAN:
					previewSkill(Skill.ID.SHARPNESS);
					break;
				case LANCER:
					previewSkill(Skill.ID.SHARPNESS);
					break;
				case ARCHER:
					previewSkill(Skill.ID.SHARPNESS);
					break;
				case MAGE:
					previewSkill(Skill.ID.SHARPNESS);
					break;
				}
			}
		});
		
		skillSub1Button2 = new JButton("");
		skillSub1Button2.setOpaque(false);
		skillSub1Button2.setFocusable(false);
		skillSub1Button2.setFocusPainted(false);
		skillSub1Button2.setContentAreaFilled(false);
		skillSub1Button2.setBorder(new LineBorder(new Color(255, 255, 255), 2, true));
		skillSub1Button2.setBounds(63, 197, 60, 60);
		leftSkillPanel.add(skillSub1Button2);
		skillSub1Button2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				switch (player.weapon.weaponClass) {
				case SWORDSMAN:
					previewSkill(Skill.ID.POWER_LIMBS);
					break;
				case LANCER:
					previewSkill(Skill.ID.POWER_LIMBS);
					break;
				case ARCHER:
					previewSkill(Skill.ID.POWER_LIMBS);
					break;
				case MAGE:
					previewSkill(Skill.ID.POWER_LIMBS);
					break;
				}
			}
		});

		skillSub2Button2 = new JButton("");
		skillSub2Button2.setOpaque(false);
		skillSub2Button2.setFocusable(false);
		skillSub2Button2.setFocusPainted(false);
		skillSub2Button2.setContentAreaFilled(false);
		skillSub2Button2.setBorder(new LineBorder(new Color(255, 255, 255), 2, true));
		skillSub2Button2.setBounds(200, 197, 60, 60);
		leftSkillPanel.add(skillSub2Button2);
		skillSub2Button2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				switch (player.weapon.weaponClass) {
				case SWORDSMAN:
					previewSkill(Skill.ID.POWER_LIMBS);
					break;
				case LANCER:
					previewSkill(Skill.ID.POWER_LIMBS);
					break;
				case ARCHER:
					previewSkill(Skill.ID.POWER_LIMBS);
					break;
				case MAGE:
					previewSkill(Skill.ID.POWER_LIMBS);
					break;
				}
			}
		});
		
		skillSub1Button3 = new JButton("");
		skillSub1Button3.setOpaque(false);
		skillSub1Button3.setFocusable(false);
		skillSub1Button3.setFocusPainted(false);
		skillSub1Button3.setContentAreaFilled(false);
		skillSub1Button3.setBorder(new LineBorder(new Color(255, 255, 255), 2, true));
		skillSub1Button3.setBounds(63, 268, 60, 60);
		leftSkillPanel.add(skillSub1Button3);
		skillSub1Button3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				switch (player.weapon.weaponClass) {
				case SWORDSMAN:
					previewSkill(Skill.ID.EXTRA_SHARP);
					break;
				case LANCER:
					previewSkill(Skill.ID.EXTRA_SHARP);
					break;
				case ARCHER:
					previewSkill(Skill.ID.EXTRA_SHARP);
					break;
				case MAGE:
					previewSkill(Skill.ID.EXTRA_SHARP);
					break;
				}
			}
		});
		
		skillSub2Button3 = new JButton("");
		skillSub2Button3.setOpaque(false);
		skillSub2Button3.setFocusable(false);
		skillSub2Button3.setFocusPainted(false);
		skillSub2Button3.setContentAreaFilled(false);
		skillSub2Button3.setBorder(new LineBorder(new Color(255, 255, 255), 2, true));
		skillSub2Button3.setBounds(200, 268, 60, 60);
		leftSkillPanel.add(skillSub2Button3);
		skillSub2Button3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				switch (player.weapon.weaponClass) {
				case SWORDSMAN:
					previewSkill(Skill.ID.EXTRA_SHARP);
					break;
				case LANCER:
					previewSkill(Skill.ID.EXTRA_SHARP);
					break;
				case ARCHER:
					previewSkill(Skill.ID.EXTRA_SHARP);
					break;
				case MAGE:
					previewSkill(Skill.ID.EXTRA_SHARP);
					break;
				}
			}
		});
		
		skillSub1Button4 = new JButton("");
		skillSub1Button4.setOpaque(false);
		skillSub1Button4.setFocusable(false);
		skillSub1Button4.setFocusPainted(false);
		skillSub1Button4.setContentAreaFilled(false);
		skillSub1Button4.setBorder(new LineBorder(new Color(255, 255, 255), 2, true));
		skillSub1Button4.setBounds(63, 339, 60, 60);
		leftSkillPanel.add(skillSub1Button4);
		skillSub1Button4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				switch (player.weapon.weaponClass) {
				case SWORDSMAN:
					previewSkill(Skill.ID.FWB);
					break;
				case LANCER:
					previewSkill(Skill.ID.FWB);
					break;
				case ARCHER:
					previewSkill(Skill.ID.FWB);
					break;
				case MAGE:
					previewSkill(Skill.ID.FWB);
					break;
				}
			}
		});
		
		skillSub2Button4 = new JButton("");
		skillSub2Button4.setOpaque(false);
		skillSub2Button4.setFocusable(false);
		skillSub2Button4.setFocusPainted(false);
		skillSub2Button4.setContentAreaFilled(false);
		skillSub2Button4.setBorder(new LineBorder(new Color(255, 255, 255), 2, true));
		skillSub2Button4.setBounds(200, 339, 60, 60);
		leftSkillPanel.add(skillSub2Button4);
		skillSub2Button4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				switch (player.weapon.weaponClass) {
				case SWORDSMAN:
					previewSkill(Skill.ID.FWB);
					break;
				case LANCER:
					previewSkill(Skill.ID.FWB);
					break;
				case ARCHER:
					previewSkill(Skill.ID.FWB);
					break;
				case MAGE:
					previewSkill(Skill.ID.FWB);
					break;
				}
			}
		});
		
		leftShopPanel = new JPanel();
		leftShopPanel.setOpaque(false);
		leftShopPanel.setBounds(10, 11, 316, 419);
		contentPane.add(leftShopPanel);
		leftShopPanel.setLayout(null);
		
		shopItemPrice1 = new JLabel(" Price1");
		shopItemPrice1.setHorizontalAlignment(SwingConstants.CENTER);
		shopItemPrice1.setForeground(Color.WHITE);
		shopItemPrice1.setBounds(10, 167, 90, 14);
		leftShopPanel.add(shopItemPrice1);
		
		shopItemPrice2 = new JLabel(" Price1");
		shopItemPrice2.setBounds(new Rectangle(113, 0, 0, 0));
		shopItemPrice2.setHorizontalAlignment(SwingConstants.CENTER);
		shopItemPrice2.setForeground(Color.WHITE);
		shopItemPrice2.setBounds(116, 167, 90, 14);
		leftShopPanel.add(shopItemPrice2);
		
		shopItemPrice3 = new JLabel(" Price1");
		shopItemPrice3.setBounds(new Rectangle(216, 0, 0, 0));
		shopItemPrice3.setHorizontalAlignment(SwingConstants.CENTER);
		shopItemPrice3.setForeground(Color.WHITE);
		shopItemPrice3.setBounds(216, 167, 90, 14);
		leftShopPanel.add(shopItemPrice3);
		
		shopItemButton1 = new JButton("");
		shopItemButton1.setBackground(new Color(25, 25, 25));
		shopItemButton1.setFocusable(false);
		shopItemButton1.setFocusPainted(false);
		shopItemButton1.setBorderPainted(false);
		shopItemButton1.setBounds(10, 66, 90, 90);
		leftShopPanel.add(shopItemButton1);
		shopItemButton1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 0;
				previewNum = shopPage == 1 ? num : num + (6 * (shopPage - 1));
				shopPreviewItem(previewNum);
			}
		});
		
		shopItemButton2 = new JButton("");
		shopItemButton2.setBackground(new Color(25, 25, 25));
		shopItemButton2.setFocusable(false);
		shopItemButton2.setFocusPainted(false);
		shopItemButton2.setBorderPainted(false);
		shopItemButton2.setBounds(113, 66, 90, 90);
		leftShopPanel.add(shopItemButton2);
		shopItemButton2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 1;
				previewNum = shopPage == 1 ? num : num + (6 * (shopPage - 1));
				shopPreviewItem(previewNum);
			}
		});
		
		shopItemButton3 = new JButton("");
		shopItemButton3.setBackground(new Color(25, 25, 25));
		shopItemButton3.setFocusable(false);
		shopItemButton3.setFocusPainted(false);
		shopItemButton3.setBorderPainted(false);
		shopItemButton3.setBounds(216, 66, 90, 90);
		leftShopPanel.add(shopItemButton3);
		shopItemButton3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 2;
				previewNum = shopPage == 1 ? num : num + (6 * (shopPage - 1));
				shopPreviewItem(previewNum);
			}
		});
		
		shopItemButton4 = new JButton("");
		shopItemButton4.setBackground(new Color(25, 25, 25));
		shopItemButton4.setFocusable(false);
		shopItemButton4.setFocusPainted(false);
		shopItemButton4.setBorderPainted(false);
		shopItemButton4.setBounds(10, 208, 90, 90);
		leftShopPanel.add(shopItemButton4);
		shopItemButton4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 3;
				previewNum = shopPage == 1 ? num : num + (6 * (shopPage - 1));
				shopPreviewItem(previewNum);
			}
		});
		
		shopItemButton5 = new JButton("");
		shopItemButton5.setBackground(new Color(25, 25, 25));
		shopItemButton5.setFocusable(false);
		shopItemButton5.setFocusPainted(false);
		shopItemButton5.setBorderPainted(false);
		shopItemButton5.setBounds(113, 208, 90, 90);
		leftShopPanel.add(shopItemButton5);
		shopItemButton5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 4;
				previewNum = shopPage == 1 ? num : num + (6 * (shopPage - 1));
				shopPreviewItem(previewNum);
			}
		});
		
		shopItemButton6 = new JButton("");
		shopItemButton6.setBackground(new Color(25, 25, 25));
		shopItemButton6.setFocusable(false);
		shopItemButton6.setFocusPainted(false);
		shopItemButton6.setBorderPainted(false);
		shopItemButton6.setBounds(216, 208, 90, 90);
		leftShopPanel.add(shopItemButton6);
		shopItemButton6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 5;
				previewNum = shopPage == 1 ? num : num + (6 * (shopPage - 1));
				shopPreviewItem(previewNum);
			}
		});
		
		shopItemPrice4 = new JLabel(" Price1");
		shopItemPrice4.setHorizontalAlignment(SwingConstants.CENTER);
		shopItemPrice4.setForeground(Color.WHITE);
		shopItemPrice4.setBounds(10, 309, 90, 14);
		leftShopPanel.add(shopItemPrice4);
		
		shopItemPrice5 = new JLabel(" Price1");
		shopItemPrice5.setHorizontalAlignment(SwingConstants.CENTER);
		shopItemPrice5.setForeground(Color.WHITE);
		shopItemPrice5.setBounds(113, 309, 90, 14);
		leftShopPanel.add(shopItemPrice5);
		
		shopItemPrice6 = new JLabel(" Price1");
		shopItemPrice6.setHorizontalAlignment(SwingConstants.CENTER);
		shopItemPrice6.setForeground(Color.WHITE);
		shopItemPrice6.setBounds(216, 309, 90, 14);
		leftShopPanel.add(shopItemPrice6);
		
		shopPrevButton = new JButton("<<");
		shopPrevButton.setBackground(new Color(128, 128, 192));
		shopPrevButton.setForeground(new Color(255, 255, 255));
		shopPrevButton.setFocusPainted(false);
		shopPrevButton.setBorderPainted(false);
		shopPrevButton.setFont(new Font("Tahoma", Font.BOLD, 11));
		shopPrevButton.setFocusable(false);
		shopPrevButton.setBounds(88, 378, 68, 30);
		leftShopPanel.add(shopPrevButton);
		shopPrevButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				shopPage--;
				shopPage = shopPage <= 0 ? 1 : shopPage;
				enterShop(currentShop);
				System.out.println(shopPage);
			}
		});
		
		shopNextButton = new JButton(">>");
		shopNextButton.setBackground(new Color(128, 128, 192));
		shopNextButton.setForeground(new Color(255, 255, 255));
		shopNextButton.setBorderPainted(false);
		shopNextButton.setFocusPainted(false);
		shopNextButton.setFont(new Font("Tahoma", Font.BOLD, 11));
		shopNextButton.setFocusable(false);
		shopNextButton.setBounds(166, 378, 68, 30);
		leftShopPanel.add(shopNextButton);
		shopNextButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				Shop activeShop = LocationManager.shop.get(currentShop);
				int maxPages = (int)(Math.ceil((double)activeShop.shopItems.size() / 6));
				shopPage++;
				shopPage = shopPage > maxPages ? maxPages : shopPage;
				enterShop(currentShop);
				System.out.println(shopPage);
			}
		});
		
		shopLabel = new JLabel("SHOP");
		shopLabel.setHorizontalAlignment(SwingConstants.CENTER);
		shopLabel.setForeground(Color.WHITE);
		shopLabel.setFont(new Font("Castellar", Font.BOLD, 20));
		shopLabel.setBounds(50, 0, 220, 55);
		leftShopPanel.add(shopLabel);
		
		shopExitButton = new JButton("X");
		shopExitButton.setForeground(Color.WHITE);
		shopExitButton.setFont(new Font("Castellar", Font.BOLD, 12));
		shopExitButton.setFocusable(false);
		shopExitButton.setBackground(new Color(255, 128, 128));
		shopExitButton.setBounds(0, 0, 50, 25);
		leftShopPanel.add(shopExitButton);
		
		rightSkillPanel = new JPanel();
		rightSkillPanel.setFocusable(false);
		rightSkillPanel.setOpaque(false);
		rightSkillPanel.setBounds(347, 11, 267, 419);
		contentPane.add(rightSkillPanel);
		rightSkillPanel.setLayout(null);
		
		skillImage = new JLabel("");
		skillImage.setHorizontalAlignment(SwingConstants.CENTER);
		skillImage.setBounds(58, 37, 160, 160);
		rightSkillPanel.add(skillImage);
		
		skillName = new JLabel("knowledge of the ancient ones");
		skillName.setFont(new Font("Castellar", Font.BOLD, 11));
		skillName.setForeground(new Color(255, 255, 255));
		skillName.setBounds(10, 208, 247, 30);
		rightSkillPanel.add(skillName);
		
		skillDescription = new JTextArea();
		skillDescription.setForeground(new Color(255, 255, 255));
		skillDescription.setText("points needed\r\nbuff\r\nbuff");
		skillDescription.setEditable(false);
		skillDescription.setBackground(new Color(25, 25, 25));
		skillDescription.setLineWrap(true);
		skillDescription.setWrapStyleWord(true);
		skillDescription.setBounds(10, 237, 247, 120);
		rightSkillPanel.add(skillDescription);
		
		skillUnlockButton = new JButton("UNLOCK");
		skillUnlockButton.setFont(new Font("Castellar", Font.BOLD, 12));
		skillUnlockButton.setFocusPainted(false);
		skillUnlockButton.setFocusable(false);
		skillUnlockButton.setBorderPainted(false);
		skillUnlockButton.setForeground(new Color(255, 255, 255));
		skillUnlockButton.setBackground(new Color(128, 128, 192));
		skillUnlockButton.setBounds(58, 378, 160, 30);
		rightSkillPanel.add(skillUnlockButton);
		
		skillPoints = new JLabel("Skill POints:");
		skillPoints.setFont(new Font("Castellar", Font.BOLD, 12));
		skillPoints.setOpaque(true);
		skillPoints.setBackground(new Color(25, 25, 25));
		skillPoints.setForeground(new Color(255, 255, 255));
		skillPoints.setBounds(10, 11, 247, 15);
		rightSkillPanel.add(skillPoints);
		shopExitButton.addActionListener(new ActionListener () {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				changeUi(uiName.MAIN_UI);
			}
		});
		
		rightShopPanel = new JPanel();
		rightShopPanel.setOpaque(false);
		rightShopPanel.setBounds(347, 11, 267, 419);
		contentPane.add(rightShopPanel);
		rightShopPanel.setLayout(null);
		
		shopItemImage = new JLabel("");
		shopItemImage.setBounds(60, 41, 160, 160);
		rightShopPanel.add(shopItemImage);
		
		shopItemName = new JLabel("KNowledge of the ancient ones");
		shopItemName.setFont(new Font("Castellar", Font.BOLD, 11));
		shopItemName.setForeground(new Color(255, 255, 255));
		shopItemName.setBounds(10, 212, 247, 30);
		rightShopPanel.add(shopItemName);
		
		shopItemDescription = new JTextArea();
		shopItemDescription.setBackground(new Color(25, 25, 25));
		shopItemDescription.setText("description, description");
		shopItemDescription.setForeground(new Color(255, 255, 255));
		shopItemDescription.setFont(new Font("Monospaced", Font.PLAIN, 12));
		shopItemDescription.setWrapStyleWord(true);
		shopItemDescription.setLineWrap(true);
		shopItemDescription.setEditable(false);
		shopItemDescription.setBounds(10, 250, 247, 110);
		rightShopPanel.add(shopItemDescription);
		
		shopBuyButton = new JButton("BUY");
		shopBuyButton.setForeground(new Color(255, 255, 255));
		shopBuyButton.setBackground(new Color(128, 128, 192));
		shopBuyButton.setFocusable(false);
		shopBuyButton.setFont(new Font("Castellar", Font.BOLD, 13));
		shopBuyButton.setBounds(89, 371, 89, 37);
		rightShopPanel.add(shopBuyButton);
		shopBuyButton.addActionListener(new ActionListener () {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				Item previewItem = LocationManager.shop.get(currentShop).shopItems.get(previewNum);
				int previewPrice = LocationManager.shop.get(currentShop).shopPrices.get(previewNum);
				if (player.gold >= previewPrice) {
					player.gold -= previewPrice;
					player.addItem(previewItem.id);
					shopCurrentGold.setText("Gold: " + Integer.toString(player.gold) + "g");
				}else {
					JPanel contentPane = new JPanel();
					JLabel lblNewLabel = new JLabel("CANT");
					lblNewLabel.setFont(new Font("Nirmala UI", Font.BOLD, 25));
					lblNewLabel.setForeground(new Color(255, 255, 255));
					lblNewLabel.setBounds(45, 38, 184, 72);
					contentPane.add(lblNewLabel);
					JOptionPane.showMessageDialog(lblNewLabel, "You do not have enough gold to buy this item!", "Insufficient Gold", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
		shopCurrentGold = new JLabel("Gold: ");
		shopCurrentGold.setFont(new Font("Castellar", Font.BOLD, 12));
		shopCurrentGold.setOpaque(true);
		shopCurrentGold.setBackground(new Color(25, 25, 25));
		shopCurrentGold.setForeground(new Color(255, 255, 255));
		shopCurrentGold.setBounds(10, 11, 247, 20);
		rightShopPanel.add(shopCurrentGold);
		
		leftInventoryPanel = new JPanel();
		leftInventoryPanel.setBackground(new Color(18, 18, 18));
		leftInventoryPanel.setBounds(10, 11, 316, 419);
		contentPane.add(leftInventoryPanel);
		
		leftQuestPanel = new JPanel();
		leftQuestPanel.setBackground(new Color(18, 18, 18));
		leftQuestPanel.setBounds(10, 11, 317, 419);
		contentPane.add(leftQuestPanel);
		leftQuestPanel.setLayout(null);
		leftQuestPanel.setVisible(false);
		
		JLabel lblNewLabel_1 = new JLabel("QUESTS");
		lblNewLabel_1.setBounds(10, 11, 297, 45);
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Castellar", Font.BOLD, 23));
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		leftQuestPanel.add(lblNewLabel_1);
		
		questButton1 = new JButton("New button");
		questButton1.setFocusable(false);
		questButton1.setForeground(new Color(255, 255, 255));
		questButton1.setBackground(new Color(128, 128, 192));
		questButton1.setBounds(10, 67, 297, 33);
		leftQuestPanel.add(questButton1);
		questButton1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				
				int num = 1;
				num = questPage == 1 ? num : num + (7 * (questPage - 1));
				Quest previewQuest = player.activeQuest.get(num-1);
				questDescription.setText(previewQuest.description);
			}
		});
		
		questButton2 = new JButton("New button");
		questButton2.setFocusable(false);
		questButton2.setBackground(new Color(128, 128, 192));
		questButton2.setForeground(new Color(255, 255, 255));
		questButton2.setBounds(10, 111, 297, 33);
		leftQuestPanel.add(questButton2);
		questButton2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				
				int num = 2;
				num = questPage == 1 ? num : num + (7 * (questPage - 1));
				Quest previewQuest = player.activeQuest.get(num-1);
				questDescription.setText(previewQuest.description);
			}
		});
		
		questButton3 = new JButton("New button");
		questButton3.setFocusable(false);
		questButton3.setBackground(new Color(128, 128, 192));
		questButton3.setForeground(new Color(255, 255, 255));
		questButton3.setBounds(10, 155, 297, 33);
		leftQuestPanel.add(questButton3);
		questButton3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				
				int num = 3;
				num = questPage == 1 ? num : num + (7 * (questPage - 1));
				Quest previewQuest = player.activeQuest.get(num-1);
				questDescription.setText(previewQuest.description);
			}
		});
		
		questButton4 = new JButton("New button");
		questButton4.setFocusable(false);
		questButton4.setBackground(new Color(128, 128, 192));
		questButton4.setForeground(new Color(255, 255, 255));
		questButton4.setBounds(10, 199, 297, 33);
		leftQuestPanel.add(questButton4);
		questButton4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				
				int num = 4;
				num = questPage == 1 ? num : num + (7 * (questPage - 1));
				Quest previewQuest = player.activeQuest.get(num-1);
				questDescription.setText(previewQuest.description);
			}
		});
		
		questButton5 = new JButton("New button");
		questButton5.setFocusable(false);
		questButton5.setBackground(new Color(128, 128, 192));
		questButton5.setForeground(new Color(255, 255, 255));
		questButton5.setBounds(10, 243, 297, 33);
		leftQuestPanel.add(questButton5);
		questButton5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				
				int num = 5;
				num = questPage == 1 ? num : num + (7 * (questPage - 1));
				Quest previewQuest = player.activeQuest.get(num-1);
				questDescription.setText(previewQuest.description);
			}
		});
		
		questButton6 = new JButton("New button");
		questButton6.setFocusable(false);
		questButton6.setBackground(new Color(128, 128, 192));
		questButton6.setForeground(new Color(255, 255, 255));
		questButton6.setBounds(10, 287, 297, 33);
		leftQuestPanel.add(questButton6);
		questButton6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				
				int num = 6;
				num = questPage == 1 ? num : num + (7 * (questPage - 1));
				Quest previewQuest = player.activeQuest.get(num-1);
				questDescription.setText(previewQuest.description);
			}
		});
		
		questButton7 = new JButton("New button");
		questButton7.setFocusable(false);
		questButton7.setBackground(new Color(128, 128, 192));
		questButton7.setForeground(new Color(255, 255, 255));
		questButton7.setBounds(10, 331, 297, 33);
		leftQuestPanel.add(questButton7);
		questButton7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				
				int num = 7;
				num = questPage == 1 ? num : num + (7 * (questPage - 1));
				Quest previewQuest = player.activeQuest.get(num-1);
				questDescription.setText(previewQuest.description);
			}
		});
		
		questPrevButton = new JButton("<<");
		questPrevButton.setFocusable(false);
		questPrevButton.setBounds(88, 375, 66, 33);
		leftQuestPanel.add(questPrevButton);
		questPrevButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				questPage--;
				questPage = questPage <= 0 ? 1 : questPage;
				changeUi(uiName.QUEST_UI);
				System.out.println(questPage);
			}
		});
		
		questNextButton = new JButton(">>");
		questNextButton.setFocusable(false);
		questNextButton.setBounds(164, 375, 66, 33);
		leftQuestPanel.add(questNextButton);
		questNextButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int maxPages = (int)(Math.ceil((double)player.activeQuest.size() / 7));
				questPage++;
				questPage = questPage > maxPages ? maxPages : questPage;
				changeUi(uiName.QUEST_UI);
				System.out.println(questPage);
			}
		});
		
		questExitButton = new JButton("X");
		questExitButton.setForeground(Color.WHITE);
		questExitButton.setFont(new Font("Castellar", Font.BOLD, 12));
		questExitButton.setFocusable(false);
		questExitButton.setBackground(new Color(255, 128, 128));
		questExitButton.setBounds(10, 11, 50, 25);
		leftQuestPanel.add(questExitButton);
		questExitButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (inSubLocation) {
					changeUi(uiName.MAIN_UI);
					System.out.println("back sub");
				}else {
					changeUi(uiName.MAIN_UI);
					System.out.println("back");
				}
			}
		});
		
		
		leftInventoryPanel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("INVENTORY");
		lblNewLabel.setFont(new Font("Castellar", Font.BOLD, 20));
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(0, 10, 316, 39);
		leftInventoryPanel.add(lblNewLabel);
		
		inventoryItemPanel = new JPanel();
		inventoryItemPanel.setBackground(new Color(25, 25, 25));
		inventoryItemPanel.setBounds(10, 62, 296, 296);
		leftInventoryPanel.add(inventoryItemPanel);
		inventoryItemPanel.setLayout(null);
		
		item1Button = new JButton("New button");
		item1Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 0;
				num = inventoryPage == 1 ? num : num + (8 * (inventoryPage - 1));
				previewItem(num);
			}
		});
		item1Button.setBackground(new Color(128, 128, 192));
		item1Button.setForeground(new Color(255, 255, 255));
		item1Button.setFocusable(false);
		item1Button.setFont(new Font("Tahoma", Font.BOLD, 11));
		item1Button.setBounds(10, 11, 240, 30);
		inventoryItemPanel.add(item1Button);
		
		item1Amount = new JLabel("1x");
		item1Amount.setHorizontalAlignment(SwingConstants.CENTER);
		item1Amount.setFont(new Font("Castellar", Font.BOLD, 11));
		item1Amount.setForeground(new Color(255, 255, 255));
		item1Amount.setBounds(250, 11, 46, 30);
		inventoryItemPanel.add(item1Amount);
		
		item2Button = new JButton("New button");
		item2Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 1;
				num = inventoryPage == 1 ? num : num + (8 * (inventoryPage - 1));
				previewItem(num);
			}
		});
		item2Button.setBackground(new Color(128, 128, 192));
		item2Button.setForeground(new Color(255, 255, 255));
		item2Button.setFocusable(false);
		item2Button.setFont(new Font("Tahoma", Font.BOLD, 11));
		item2Button.setBounds(10, 46, 240, 30);
		inventoryItemPanel.add(item2Button);
		
		item2Amount = new JLabel("1x");
		item2Amount.setHorizontalAlignment(SwingConstants.CENTER);
		item2Amount.setForeground(Color.WHITE);
		item2Amount.setFont(new Font("Castellar", Font.BOLD, 11));
		item2Amount.setBounds(250, 46, 46, 30);
		inventoryItemPanel.add(item2Amount);
		
		item3Button = new JButton("New button");
		item3Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 2;
				num = inventoryPage == 1 ? num : num + (8 * (inventoryPage - 1));
				previewItem(num);
			}
		});
		item3Button.setBackground(new Color(128, 128, 192));
		item3Button.setForeground(new Color(255, 255, 255));
		item3Button.setFocusable(false);
		item3Button.setFont(new Font("Tahoma", Font.BOLD, 11));
		item3Button.setBounds(10, 81, 240, 30);
		inventoryItemPanel.add(item3Button);
		
		item3Amount = new JLabel("1x");
		item3Amount.setHorizontalAlignment(SwingConstants.CENTER);
		item3Amount.setForeground(Color.WHITE);
		item3Amount.setFont(new Font("Castellar", Font.BOLD, 11));
		item3Amount.setBounds(250, 81, 46, 30);
		inventoryItemPanel.add(item3Amount);
		
		item4Button = new JButton("New button");
		item4Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 3;
				num = inventoryPage == 1 ? num : num + (8 * (inventoryPage - 1));
				previewItem(num);
			}
		});
		item4Button.setBackground(new Color(128, 128, 192));
		item4Button.setForeground(new Color(255, 255, 255));
		item4Button.setFocusable(false);
		item4Button.setFont(new Font("Tahoma", Font.BOLD, 11));
		item4Button.setBounds(10, 116, 240, 30);
		inventoryItemPanel.add(item4Button);
		
		item4Amount = new JLabel("1x");
		item4Amount.setHorizontalAlignment(SwingConstants.CENTER);
		item4Amount.setForeground(Color.WHITE);
		item4Amount.setFont(new Font("Castellar", Font.BOLD, 11));
		item4Amount.setBounds(250, 116, 46, 30);
		inventoryItemPanel.add(item4Amount);
		
		item5Button = new JButton("New button");
		item5Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 4;
				num = inventoryPage == 1 ? num : num + (8 * (inventoryPage - 1));
				previewItem(num);
			}
		});
		item5Button.setBackground(new Color(128, 128, 192));
		item5Button.setForeground(new Color(255, 255, 255));
		item5Button.setFocusable(false);
		item5Button.setFont(new Font("Tahoma", Font.BOLD, 11));
		item5Button.setBounds(10, 151, 240, 30);
		inventoryItemPanel.add(item5Button);
		
		item5Amount = new JLabel("1x");
		item5Amount.setHorizontalAlignment(SwingConstants.CENTER);
		item5Amount.setForeground(Color.WHITE);
		item5Amount.setFont(new Font("Castellar", Font.BOLD, 11));
		item5Amount.setBounds(250, 151, 46, 30);
		inventoryItemPanel.add(item5Amount);
		
		item6Button = new JButton("New button");
		item6Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 5;
				num = inventoryPage == 1 ? num : num + (8 * (inventoryPage - 1));
				previewItem(num);
			}
		});
		item6Button.setBackground(new Color(128, 128, 192));
		item6Button.setForeground(new Color(255, 255, 255));
		item6Button.setFocusable(false);
		item6Button.setFont(new Font("Tahoma", Font.BOLD, 11));
		item6Button.setBounds(10, 186, 240, 30);
		inventoryItemPanel.add(item6Button);
		
		item6Amount = new JLabel("1x");
		item6Amount.setHorizontalAlignment(SwingConstants.CENTER);
		item6Amount.setForeground(Color.WHITE);
		item6Amount.setFont(new Font("Castellar", Font.BOLD, 11));
		item6Amount.setBounds(250, 186, 46, 30);
		inventoryItemPanel.add(item6Amount);
		
		item7Button = new JButton("New button");
		item7Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 6;
				num = inventoryPage == 1 ? num : num + (8 * (inventoryPage - 1));
				previewItem(num);
			}
		});
		item7Button.setBackground(new Color(128, 128, 192));
		item7Button.setForeground(new Color(255, 255, 255));
		item7Button.setFocusable(false);
		item7Button.setFont(new Font("Tahoma", Font.BOLD, 11));
		item7Button.setBounds(10, 221, 240, 30);
		inventoryItemPanel.add(item7Button);
		
		item7Amount = new JLabel("1x");
		item7Amount.setHorizontalAlignment(SwingConstants.CENTER);
		item7Amount.setForeground(Color.WHITE);
		item7Amount.setFont(new Font("Castellar", Font.BOLD, 11));
		item7Amount.setBounds(250, 221, 46, 30);
		inventoryItemPanel.add(item7Amount);
		
		item8Button = new JButton("New button");
		item8Button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int num = 7;
				num = inventoryPage == 1 ? num : num + (8 * (inventoryPage - 1));
				previewItem(num);
			}
		});
		item8Button.setBackground(new Color(128, 128, 192));
		item8Button.setForeground(new Color(255, 255, 255));
		item8Button.setFocusable(false);
		item8Button.setFont(new Font("Tahoma", Font.BOLD, 11));
		item8Button.setBounds(10, 256, 240, 30);
		inventoryItemPanel.add(item8Button);
		
		item8Amount = new JLabel("1x");
		item8Amount.setHorizontalAlignment(SwingConstants.CENTER);
		item8Amount.setForeground(Color.WHITE);
		item8Amount.setFont(new Font("Castellar", Font.BOLD, 11));
		item8Amount.setBounds(250, 256, 46, 30);
		inventoryItemPanel.add(item8Amount);
		
		inventoryButtonPanel = new JPanel();
		inventoryButtonPanel.setBackground(new Color(18, 18, 18));
		inventoryButtonPanel.setBounds(10, 369, 296, 39);
		leftInventoryPanel.add(inventoryButtonPanel);
		inventoryButtonPanel.setLayout(null);
		
		inventoryPrevButton = new JButton("<<");
		inventoryPrevButton.setFocusable(false);
		inventoryPrevButton.setForeground(new Color(255, 255, 255));
		inventoryPrevButton.setBackground(new Color(128, 128, 192));
		inventoryPrevButton.setFont(new Font("Castellar", Font.BOLD, 12));
		inventoryPrevButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				inventoryPage--;
				inventoryPage = inventoryPage <= 0 ? 1 : inventoryPage;
				changeUi(uiName.INVENTORY_UI);
				System.out.println(inventoryPage);
			}
		});
		inventoryPrevButton.setBounds(80, 11, 50, 25);
		inventoryButtonPanel.add(inventoryPrevButton);
		
		inventoryNextButton = new JButton(">>");
		inventoryNextButton.setFocusable(false);
		inventoryNextButton.setForeground(new Color(255, 255, 255));
		inventoryNextButton.setBackground(new Color(128, 128, 192));
		inventoryNextButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.UI_CLICK).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.UI_CLICK).play();
				int maxPages = (int)(Math.ceil((double)player.bag.size() / 8));
				inventoryPage++;
				inventoryPage = inventoryPage > maxPages ? 1 : inventoryPage;
				changeUi(uiName.INVENTORY_UI);
			}
		});
		inventoryNextButton.setFont(new Font("Castellar", Font.BOLD, 12));
		inventoryNextButton.setBounds(167, 11, 50, 25);
		inventoryButtonPanel.add(inventoryNextButton);
		
		inventoryExitButton = new JButton("X");
		inventoryExitButton.setForeground(Color.WHITE);
		inventoryExitButton.setFont(new Font("Castellar", Font.BOLD, 12));
		inventoryExitButton.setFocusable(false);
		inventoryExitButton.setBackground(new Color(255, 128, 128));
		inventoryExitButton.setBounds(10, 10, 50, 25);
		leftInventoryPanel.add(inventoryExitButton);
		inventoryExitButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudioManager.audio.get(Audio.Id.BAG_CLOSE).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.BAG_CLOSE).play();
				
				if (inBattle) {
					//back();
					changeUi(uiName.BATTLE_UI);
					System.out.println("back battle");
				}else if (inSubLocation) {
					//goBackSub();
					changeUi(uiName.MAIN_UI);
					System.out.println("back sub");
				}else if (inDungeon){
					changeUi(uiName.DUNGEON_UI);
					System.out.println("back dungeon");
				}else {
					//goBack();
					changeUi(uiName.MAIN_UI);
					System.out.println("back");
				}
				
			}
		});
		
		rightQuestPanel = new JPanel();
		rightQuestPanel.setBackground(new Color(18, 18, 18));
		rightQuestPanel.setBounds(349, 11, 265, 419);
		contentPane.add(rightQuestPanel);
		rightQuestPanel.setLayout(null);
		
		questDescription = new JTextArea();
		questDescription.setWrapStyleWord(true);
		questDescription.setLineWrap(true);
		questDescription.setText("add exit button\r\noks na yun");
		questDescription.setBackground(new Color(25, 25, 25));
		questDescription.setForeground(new Color(255, 255, 255));
		questDescription.setBounds(10, 11, 245, 397);
		rightQuestPanel.add(questDescription);
		
		rightInventoryPanel = new JPanel();
		rightInventoryPanel.setBackground(new Color(25, 25, 25));
		rightInventoryPanel.setForeground(new Color(0, 0, 0));
		rightInventoryPanel.setBounds(348, 11, 266, 419);
		contentPane.add(rightInventoryPanel);
		rightInventoryPanel.setLayout(null);
		
		itemImage = new JLabel("");
		itemImage.setBounds(59, 11, 150, 150);
		rightInventoryPanel.add(itemImage);
		
		inventoryItemName = new JLabel("New label");
		inventoryItemName.setFont(new Font("Castellar", Font.BOLD, 10));
		inventoryItemName.setForeground(new Color(255, 255, 255));
		inventoryItemName.setBounds(10, 171, 246, 25);
		rightInventoryPanel.add(inventoryItemName);
		
		inventoryItemInfo = new JTextArea();
		inventoryItemInfo.setForeground(new Color(255, 255, 255));
		inventoryItemInfo.setWrapStyleWord(true);
		inventoryItemInfo.setLineWrap(true);
		inventoryItemInfo.setFocusable(false);
		inventoryItemInfo.setEditable(false);
		inventoryItemInfo.setBackground(new Color(18, 18, 18));
		inventoryItemInfo.setFont(new Font("Monospaced", Font.PLAIN, 12));
		inventoryItemInfo.setBounds(10, 207, 246, 165);
		rightInventoryPanel.add(inventoryItemInfo);
		inventoryItemInfo.setColumns(10);
		
		inventoryUseButton = new JButton("USE");
		inventoryUseButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				switch (previewItem.getType()) {
				case Item.Type.WEAPON:
					Weapon thisWeapon = (Weapon)previewItem;
					thisWeapon.equipItem(previewNum);
					 AudioManager.audio.get(Audio.Id.WEAPON_SWAP).volSet(uiVol);
					 AudioManager.audio.get(Audio.Id.WEAPON_SWAP).play();
					break;
				case Item.Type.EQUIPMENT:
					break;
				case Item.Type.POTION:
					Potion thisPotion = (Potion)previewItem;
					thisPotion.usePotion();
					System.out.println(player.mana);
					player.displayStats();
					break;
				case ORB:
					ElementalOrb thisOrb = (ElementalOrb)previewItem;
					thisOrb.useOrb();
					JOptionPane.showMessageDialog(lblNewLabel, "Element FUsed!", "Congratulations!", JOptionPane.INFORMATION_MESSAGE);
					break;
				}
			}
		});
		inventoryUseButton.setFont(new Font("Castellar", Font.BOLD, 12));
		inventoryUseButton.setBounds(10, 383, 115, 25);
		rightInventoryPanel.add(inventoryUseButton);
		
		inventoryDiscardButton = new JButton("DISCARD");
		inventoryDiscardButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				player.discardItem(previewItem);
				AudioManager.audio.get(Audio.Id.DISCARD_ITEM).volSet(uiVol);
				AudioManager.audio.get(Audio.Id.DISCARD_ITEM).play();
			}
		});
		
		inventoryDiscardButton.setFont(new Font("Castellar", Font.BOLD, 12));
		inventoryDiscardButton.setBounds(141, 383, 115, 25);
		rightInventoryPanel.add(inventoryDiscardButton);
		
		
		
		leftMainPanel = new JPanel();
		leftMainPanel.setBackground(new Color(18, 18, 18));
		leftMainPanel.setBounds(10, 11, 316, 419);
		contentPane.add(leftMainPanel);
		leftMainPanel.setLayout(null);
		
		textPanel = new JPanel();
		textPanel.setBounds(10, 290, 296, 118);
		leftMainPanel.add(textPanel);
		textPanel.setLayout(null);
		textPanel.setBackground(new Color(25, 25, 25));
		
		output = new JTextArea();
		output.setLineWrap(true);
		output.setWrapStyleWord(true);
		output.setForeground(Color.WHITE);
		output.setFont(new Font("Yu Gothic Medium", Font.PLAIN, 12));
		output.setEditable(false);
		output.setBackground(new Color(25, 25, 25));
		output.setBounds(10, 23, 276, 84);
		textPanel.add(output);
		
		nameBox = new JLabel("");
		nameBox.setForeground(Color.WHITE);
		nameBox.setFont(new Font("Tahoma", Font.BOLD, 11));
		nameBox.setBounds(10, 5, 276, 16);
		textPanel.add(nameBox);
		
		npcImage = new JLabel("");
		npcImage.setBounds(74, 120, 150, 150);
		leftMainPanel.add(npcImage);
		npcImage.setForeground(new Color(255, 0, 0));
		npcImage.setBackground(new Color(18, 18, 18));
		npcImage.setHorizontalAlignment(SwingConstants.CENTER);
		
		backgroundImg = new JLabel("");
		backgroundImg.setBounds(10, 95, 296, 175);
		leftMainPanel.add(backgroundImg);
		backgroundImg.setForeground(new Color(0, 0, 255));
		backgroundImg.setHorizontalAlignment(SwingConstants.CENTER);
		
		enemyPanel = new JPanel();
		enemyPanel.setBackground(new Color(25, 25, 25));
		enemyPanel.setBounds(10, 11, 296, 45);
		leftMainPanel.add(enemyPanel);
		enemyPanel.setLayout(null);
		
		enemyHealth = new JLabel("hp");
		enemyHealth.setBounds(56, 20, 80, 14);
		enemyPanel.add(enemyHealth);
		enemyHealth.setForeground(Color.WHITE);
		enemyHealth.setBackground(Color.WHITE);
		
		enemyHealthBar = new JProgressBar();
		enemyHealthBar.setBounds(85, 22, 146, 14);
		enemyPanel.add(enemyHealthBar);
		enemyHealthBar.setStringPainted(true);
		enemyHealthBar.setForeground(Color.RED);
		enemyHealthBar.setBackground(new Color(21, 21, 21));
		
		separator_2 = new JSeparator();
		separator_2.setOrientation(SwingConstants.VERTICAL);
		separator_2.setBounds(45, 0, 30, 45);
		enemyPanel.add(separator_2);
		
		enemyName = new JLabel("enemy name");
		enemyName.setBounds(56, 6, 207, 14);
		enemyPanel.add(enemyName);
		enemyName.setForeground(Color.WHITE);
		enemyName.setBackground(Color.WHITE);
		
		enemyImage = new JLabel("");
		enemyImage.setBounds(0, 0, 45, 45);
		enemyPanel.add(enemyImage);
		enemyHealthBar.setVisible(false);
		
	}
	
	//TODO
	static public void changeUi(uiName name) {
		currentUi = name;
		switch (name) {
		case uiName.DIALOGUE_UI:
			leftInventoryPanel.setVisible(false);
			rightInventoryPanel.setVisible(false);
			leftMainPanel.setVisible(true);
			rightMainPanel.setVisible(true);
			enemyPanel.setVisible(false);
			statPanel.setVisible (false);
			break;
		case uiName.MAIN_UI:
			buttonPanel.setVisible(true);
			dungeonButtonPanel.setVisible(false);
			leftQuestPanel.setVisible(false);
			rightQuestPanel.setVisible(false);
			leftInventoryPanel.setVisible(false);
			rightInventoryPanel.setVisible(false);
			leftMainPanel.setVisible(true);
			rightMainPanel.setVisible(true);
			enemyPanel.setVisible(false);
			statPanel.setVisible (true);
			statInventoryButton.setVisible(true);
			statSkillButton.setVisible(true);
			statSaveButton.setVisible(true);
			leftShopPanel.setVisible(false);
			rightShopPanel.setVisible(false);
			leftSkillPanel.setVisible(false);
			rightSkillPanel.setVisible(false);
			break;
		case uiName.INVENTORY_UI:
			
			try {
				switch(previewItem.getType()) {
				case Item.Type.WEAPON:
					Weapon weapon = (Weapon)previewItem;
					inventoryUseButton.setText("EQUIP");
					inventoryItemInfo.setText("Type: Weapon \nElement: " + weapon.element + "\nDamage: " + weapon.damage);
					break;
				case Item.Type.EQUIPMENT:
					inventoryUseButton.setText("EQUIP");
					break;
				case Item.Type.POTION:
					inventoryUseButton.setText("USE");
					break;
				}
				inventoryDiscardButton.setText("DISCARD");
			} catch (NullPointerException e) {
				RPG_UI.itemImage.setVisible(false);
				RPG_UI.inventoryItemName.setVisible(false);
				RPG_UI.inventoryUseButton.setVisible(false);
				RPG_UI.inventoryDiscardButton.setVisible(false);
				RPG_UI.inventoryItemInfo.setVisible(false);
			}
			JButton[] buttons = {

					item1Button,
					item2Button,
					item3Button,
					item4Button,
					item5Button,
					item6Button,
					item7Button,
					item8Button,
			};
			JLabel[] amounts = {
			
					item1Amount,
					item2Amount,
					item3Amount,
					item4Amount,
					item5Amount,
					item6Amount,
					item7Amount,
					item8Amount,
			};
			
			int buttonNum = 0;
			int x = 0;
			x = inventoryPage == 1 ? 0 : x + (8 * (inventoryPage - 1));
			System.out.println("x is: " + x);
			leftMainPanel.setVisible(false);
			rightMainPanel.setVisible(false);
			leftInventoryPanel.setVisible(true);
			rightInventoryPanel.setVisible(true);
			leftQuestPanel.setVisible(false);
			rightQuestPanel.setVisible(false);
			for (int i = 0 + x; i < (8 * inventoryPage); i++ ) {
				System.out.println("for" + i);
				try {
					System.out.println(player.bag.get(i).name);
					buttons[buttonNum].setText(player.bag.get(i).name);
					buttons[buttonNum].setEnabled(true);
					buttons[buttonNum].setVisible(true);
					amounts[buttonNum].setText(Integer.toString(player.bag.get(i).quantity) + "x");
				}catch(IndexOutOfBoundsException e) {
					System.out.println("catch 1");
					try {
						buttons[buttonNum].setText("");
						buttons[buttonNum].setEnabled(false);
						buttons[buttonNum].setVisible(false);
						amounts[buttonNum].setText("");
					} catch (IndexOutOfBoundsException e1) {
						System.out.println("catch 2");
					}
				}
				System.out.println("line");
				buttonNum++;
			}
			
			break;
		case uiName.BATTLE_UI:
			buttonPanel.setVisible(true);
			dungeonButtonPanel.setVisible(false);
			leftInventoryPanel.setVisible(false);
			rightInventoryPanel.setVisible(false);
			leftMainPanel.setVisible(true);
			rightMainPanel.setVisible(true);
			enemyPanel.setVisible(true);
			statPanel.setVisible (true);
			statInventoryButton.setVisible(false);
			statSkillButton.setVisible(false);
			statSaveButton.setVisible(false);
			break;
			
		case uiName.QUEST_UI:
			leftMainPanel.setVisible(false);
			rightMainPanel.setVisible(false);
			leftQuestPanel.setVisible(true);
			rightQuestPanel.setVisible(true);
			
			JButton[] questButtons = {
					questButton1,
					questButton2,
					questButton3,
					questButton4,
					questButton5,
					questButton6,
					questButton7,
				};
			int btnNum = 0;
			int y = 0;
			y = questPage == 1 ? 0 : y + (7 * (questPage - 1));
			for (int i = 0 + y; i < (7 * questPage); i++) {
				try {
					questButtons[btnNum].setText(player.activeQuest.get(i).name);
					questButtons[btnNum].setVisible(true);
				}catch(IndexOutOfBoundsException e) {
					questButtons[btnNum].setText("");
					questButtons[btnNum].setVisible(false);
				}
				btnNum++;
			}
			
			break;
			
		case SHOP_UI:
			leftMainPanel.setVisible(false);
			rightMainPanel.setVisible(false);
			leftShopPanel.setVisible(true);
			rightShopPanel.setVisible(true);
			break;
			
		case DUNGEON_UI:
			statPanel.setVisible (true);
			statInventoryButton.setVisible(false);
			statSkillButton.setVisible(false);
			statSaveButton.setVisible(false);
			leftMainPanel.setVisible(true);
			rightMainPanel.setVisible(true);
			leftInventoryPanel.setVisible(false);
			rightInventoryPanel.setVisible(false);
			buttonPanel.setVisible(false);
			dungeonButtonPanel.setVisible(true);
			leftSkillPanel.setVisible(false);
			rightSkillPanel.setVisible(false);
			break;
			
		case SKILLS_UI:
			leftMainPanel.setVisible(false);
			rightMainPanel.setVisible(false);
			leftSkillPanel.setVisible(true);
			rightSkillPanel.setVisible(true);
			skillImage.setVisible(false);
			skillName.setVisible(false);
			skillDescription.setVisible(false);
			skillUnlockButton.setVisible(false);

			
			JButton[] subButtons1 = {
					skillSub1Button1,
					skillSub1Button2,
					skillSub1Button3,
					skillSub1Button4
			};
			JButton[] subButtons2 = {
					skillSub2Button1,
					skillSub2Button2,
					skillSub2Button3,
					skillSub2Button4
			};
			
			Skill mainSkill = SkillManager.skills.get(Skill.ID.BASE_SKILL);
			Skill[] classSubSkills1 = {};
			Skill[] classSubSkills2 = {};
			switch (player.weapon.weaponClass) {
			case SWORDSMAN:
				classSubSkills1 = new Skill[] {
						SkillManager.skills.get(Skill.ID.SHARPNESS),
						SkillManager.skills.get(Skill.ID.POWER_LIMBS),
						SkillManager.skills.get(Skill.ID.EXTRA_SHARP),
						SkillManager.skills.get(Skill.ID.FWB),
				};
				classSubSkills2 = new Skill[] {
						SkillManager.skills.get(Skill.ID.SHARPNESS),
						SkillManager.skills.get(Skill.ID.POWER_LIMBS),
						SkillManager.skills.get(Skill.ID.EXTRA_SHARP),
						SkillManager.skills.get(Skill.ID.FWB),
				};
				break;
			case LANCER:
				classSubSkills1 = new Skill[] {
						SkillManager.skills.get(Skill.ID.SHARPNESS),
						SkillManager.skills.get(Skill.ID.POWER_LIMBS),
						SkillManager.skills.get(Skill.ID.EXTRA_SHARP),
						SkillManager.skills.get(Skill.ID.FWB),
				};
				classSubSkills2 = new Skill[] {
						SkillManager.skills.get(Skill.ID.SHARPNESS),
						SkillManager.skills.get(Skill.ID.POWER_LIMBS),
						SkillManager.skills.get(Skill.ID.EXTRA_SHARP),
						SkillManager.skills.get(Skill.ID.FWB),
				};
				break;
			case ARCHER:
				classSubSkills1 = new Skill[] {
						SkillManager.skills.get(Skill.ID.SHARPNESS),
						SkillManager.skills.get(Skill.ID.POWER_LIMBS),
						SkillManager.skills.get(Skill.ID.EXTRA_SHARP),
						SkillManager.skills.get(Skill.ID.FWB),
				};
				classSubSkills2 = new Skill[] {
						SkillManager.skills.get(Skill.ID.SHARPNESS),
						SkillManager.skills.get(Skill.ID.POWER_LIMBS),
						SkillManager.skills.get(Skill.ID.EXTRA_SHARP),
						SkillManager.skills.get(Skill.ID.FWB),
				};
				break;
			case MAGE:
				classSubSkills1 = new Skill[] {
						SkillManager.skills.get(Skill.ID.SHARPNESS),
						SkillManager.skills.get(Skill.ID.POWER_LIMBS),
						SkillManager.skills.get(Skill.ID.EXTRA_SHARP),
						SkillManager.skills.get(Skill.ID.FWB),
				};
				classSubSkills2 = new Skill[] {
						SkillManager.skills.get(Skill.ID.SHARPNESS),
						SkillManager.skills.get(Skill.ID.POWER_LIMBS),
						SkillManager.skills.get(Skill.ID.EXTRA_SHARP),
						SkillManager.skills.get(Skill.ID.FWB),
				};
				break;
			}
			
			skillPoints.setText("Skill Points: " + Integer.toString(player.skillPoint));
			skillMainButton.setIcon(new ImageIcon(new ImageIcon(mainSkill.imagePath).getImage().getScaledInstance(60, 60, Image.SCALE_DEFAULT)));
			for (int i = 0; i < 4; i++) {
				subButtons1[i].setIcon(new ImageIcon(new ImageIcon(classSubSkills1[i].imagePath).getImage().getScaledInstance(60, 60, Image.SCALE_DEFAULT)));
				subButtons2[i].setIcon(new ImageIcon(new ImageIcon(classSubSkills2[i].imagePath).getImage().getScaledInstance(60, 60, Image.SCALE_DEFAULT)));
			}
			break;
		}
		currentUi = name;
	}
	
	static public void startGame(PlayerPosition position) {
		Audio introBgm = new Audio("resource/audio/Medieval Music Cobblestone Village.wav");
		//introBgm.play();
		//introBgm.loop();	
		bgSize = new int[] {backgroundImg.getHeight(), backgroundImg.getWidth()};
		npcBoxSize = new int[] {npcImage.getHeight(), npcImage.getWidth()};
		changeLocation(Location.Id.WAGLI_FOREST);
		RPG_UI.position = position;
		
	
		
		
		player.health = 100;
		player.displayStats();
		
		button1.setText("");
		button2.setText("");
		button3.setText("");
		button4.setText("");
		enemyName.setText("");
		enemyHealth.setText("");
		changeUi(uiName.DIALOGUE_UI);
		
		RPG_UI.prepareText("Welcome to Age of Elementals! \nAre you ready to explore?");
		
		
		button1.setText("Continue");
		button2.setEnabled(false);
		button3.setEnabled(false);
		button4.setEnabled(false);
		
		
		//backgroundImg.setIcon(new ImageIcon(new ImageIcon("resource/images/WagliForest.png").getImage().getScaledInstance(bgSize[1], bgSize[0], Image.SCALE_DEFAULT)));
		
	}
	 
	
	public void showWindow() {
		this.setVisible(true);
		player = new Player(username, 100, 7, 20, 25, 10, 1, ItemManager.item.get(Item.Id.FISTS) ,"");
		player.displayStats();
		startGame(PlayerPosition.WELCOME);
		
	}
	
	public void saveGame() {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter("saveFile.txt"));
			
			bw.write(player.name);
			bw.newLine();
			bw.write(Integer.toString(player.health));
			bw.newLine();
			bw.write(Integer.toString(player.maxHealth));
			bw.newLine();
			bw.write(Integer.toString(player.damage));
			bw.newLine();
			bw.write(Integer.toString(player.speed));
			bw.newLine();
			bw.write(Integer.toString(player.mana));
			bw.newLine();
			bw.write(Integer.toString(player.maxMana));
			bw.newLine();
			bw.write(Integer.toString(player.defense));
			bw.newLine();
			bw.write(Integer.toString(player.gold));
			bw.newLine();
			bw.write(Integer.toString(player.level));
			bw.newLine();
			bw.write(Integer.toString(player.xp));
			bw.newLine();
			bw.write(Integer.toString(player.skillPoint));
			bw.newLine();
			bw.write(player.weapon.id.toString());
			bw.newLine();
			bw.write(player.weapon.element.toString());
			bw.newLine();
			bw.write(player.weapon.weaponClass.toString());
			bw.newLine();
			bw.write(Integer.toString(player.bag.size()));
			bw.newLine();
			for (Item item : player.bag) {
				bw.write(item.type.toString());
				bw.newLine();
				bw.write(Integer.toString(item.quantity));
				bw.newLine();
				bw.write(item.id.toString());
				bw.newLine();
				if (item.type == Item.Type.WEAPON) {
					Weapon weapon = (Weapon)item;
					bw.write(weapon.element.toString());
					bw.newLine();
					bw.write(weapon.weaponClass.toString());
					bw.newLine();
				}
			}
			bw.write(Integer.toString(player.activeQuest.size()));
			bw.newLine();
			for (Quest quest : player.activeQuest) {
				bw.write(Boolean.toString(quest.isCompleted));
				bw.newLine();
				bw.write(quest.id.toString());
				bw.newLine();
			}
			bw.write(position.toString());
			bw.newLine();
			bw.write(currentLocation.toString());
			bw.newLine();
			
			JLabel lblNewLabel = new JLabel();
			JOptionPane.showMessageDialog(lblNewLabel, "Progress Saved!", "Congratulations!", JOptionPane.INFORMATION_MESSAGE);
			bw.close();
		} catch (IOException e1) {}
	}
	
	public void loadGame (BufferedReader br) {
		this.setVisible(true);
		//TODO
		try {
			bgSize = new int[] {backgroundImg.getHeight(), backgroundImg.getWidth()};
			npcBoxSize = new int[] {npcImage.getHeight(), npcImage.getWidth()};
			player.name = br.readLine();
			player.health = Integer.parseInt(br.readLine());
			player.maxHealth = Integer.parseInt(br.readLine());
			player.damage = Integer.parseInt(br.readLine());
			player.speed = Integer.parseInt(br.readLine());
			player.mana = Integer.parseInt(br.readLine());
			player.maxMana = Integer.parseInt(br.readLine());
			player.defense = Integer.parseInt(br.readLine());
			player.gold = Integer.parseInt(br.readLine());
			player.level = Integer.parseInt(br.readLine());
			player.xp = Integer.parseInt(br.readLine());
			player.skillPoint = Integer.parseInt(br.readLine());
			player.weapon = (Weapon)ItemManager.item.get(Item.Id.valueOf(br.readLine()));
			player.weapon.element = Element.valueOf(br.readLine());
			player.weapon.weaponClass = Weapon.WeaponClass.valueOf(br.readLine());
			player.weapon.quantity++;
			int bagSize = Integer.parseInt(br.readLine());
			for(int i = 0; i < bagSize; i++) {
				Item.Type type = Item.Type.valueOf(br.readLine());
				int itemQuantity = Integer.parseInt(br.readLine());
				Item.Id id = Item.Id.valueOf(br.readLine());
				for (int j = 0; j < itemQuantity; j++) {
					player.addItem(id);
				}
				if (type == Item.Type.WEAPON) {
					Element weaponElement = Element.valueOf(br.readLine());
					Weapon.WeaponClass weaponClass = Weapon.WeaponClass.valueOf(br.readLine());
					Weapon weapon = (Weapon)ItemManager.item.get(id);
					weapon.element = weaponElement;
					weapon.weaponClass = weaponClass;
				}
				
			}
			int questSize = Integer.parseInt(br.readLine());
			for (int i = 0; i < questSize; i++) {
				boolean completed = Boolean.valueOf(br.readLine());
				Quest.Id id = Quest.Id.valueOf(br.readLine());
				Quest quest = QuestManager.quest.get(id);
				player.addQuest(id, true);
				if (completed)
					quest.endQuest();
				else 
					quest.startQuest();
			}
			position = PlayerPosition.valueOf(br.readLine());
			Location.Id location = Location.Id.valueOf(br.readLine());
			changeLocation(location);
			
			player.displayStats();
			changeUi(uiName.MAIN_UI);
			
			br.close();
		} catch (IOException e) {}
	}
	
	static public void prepareDialogue(String text) {
		RPG_UI.dialogues = text;
		RPG_UI.text = dialogues;
		i=0;
		output.setText("");
		timer.start();
	}
	
	static public void prepareText(String text) {
		RPG_UI.text = text;
		i=0;
		output.setText("");
		timer.start();
	}
	
	static Timer timer = new Timer(35, new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
			
			
			char characters[] = text.toCharArray();
			
			
			String addCharacter = "" + characters[i];
			output.append(addCharacter);
			i++;
			
			if(i == characters.length) {
				i = 0;
				timer.stop();
			}
			
			
			
		}
	});


	public void playerAction() {
		Location loc = LocationManager.location.get(currentLocation);
		Location subLoc = LocationManager.subLocation.get(currentSubLocation);
		
		switch(position) {
		case WELCOME:
			switch(playerChoice) {
			case "c1": 
				if(debugMode) {
					debugMode();
					//weaponAsk();
				}else {
					//full game mode
					journeyStart();
				}
				break;
			case "c2": break;
			case "c3": break;
			case "c4": break;
			}
		break; 
		
		/*
		case DEMO_CHOOSE_WEAPON:
			switch(playerChoice) {
			case "c1": chooseSwordWeapon(); break;
			case "c2": chooseSpearWeapon(); break;
			case "c3": chooseBowWeapon(); break;
			case "c4": chooseStaffWeapon(); break;
			}
		break;
		
		case DEMO_WEAPON_SELECTED:
			switch(playerChoice) {
			case "c1": firstEncounter = true; enemyEncounter(allEnemies.enemy.get(EnemyID.GOBLIN)); break;
			case "c2": break;
			case "c3": break;
			case "c4": break;
			}
		break; 
		*/
		
		
		
		/*
		case DEMO_FIRST_WIN:
			switch(playerChoice) {
			case "c1": demoOminousManEncounter(); System.out.print("tap"); break;
			case "c2": break;
			case "c3": break;
			case "c4": break;
			}
		break;
		*/
		
		
		
		/*
		case DEMO_ELEMENT_ASK:
			switch(playerChoice) {
			case "c1": demoElementAsk(); break;
			case "c2": break;
			case "c3": break;
			case "c4": break;
			}
		break;
		
		case DEMO_ELEMENT_SELECTION:
			switch(playerChoice) {
			case "c1": chooseAir(); break;
			case "c2": chooseGrass(); break;
			case "c3": chooseFire(); break;
			case "c4": chooseWater(); break;
			}
		break;
		
		case DEMO_ELEMENT_SELECTED:
			switch(playerChoice) {
			case "c1": firstEncounter = false; secondEncounter = true; enemyEncounter(allEnemies.enemy.get(EnemyID.WOLF)); break;
			case "c2": break;
			case "c3": break;
			case "c4": break;
			}
		break;
		
		//BUTTON DOUBLES
		case DEMO_SECOND_WIN:
			switch(playerChoice) {
			case "c1": demoCastleWalls(); break;
			case "c2": break;
			case "c3": break;
			case "c4": break;
			}
		break;
		
		case DEMO_BAUSERST_GUARD_ENCOUNTER:
			switch(playerChoice) {
			case "c1": enterBauserst(); break;
			case "c2": attackGuard(); break;
			case "c3": break;
			case "c4": break;
			}
		break;
		*/
		
		case BATTLE:
			switch(playerChoice) {
			case "c1": pickAttack(); break;
			case "c2": player.defend(activeEnemy); break;
			case "c3": openBag(); inBattle = true;
			case "c4": playerRun();
			}
		break;
		
		case ASK_ATTACK:
			switch(playerChoice) {
			case "c1": battle.chosenAttack = 0; battle.playerTurnAttack(); break;
			case "c2": battle.chosenAttack = 1; battle.playerTurnAttack(); break;
			case "c3": battle.chosenAttack = 2; battle.playerTurnAttack(); break;
			case "c4": back(); break;
			}
			System.out.println(battle.chosenAttack);
		break;
		
		case PICK_ATTACK:
			switch(playerChoice) {
			case "c1": player.attack(activeEnemy, 0); break;
			case "c2": player.attack(activeEnemy, 1); break;
			case "c3": player.attack(activeEnemy, 2); break;
			case "c4": back(); break;
			}
		break;
		
		case IN_DIALOGUE:
			switch(playerChoice) {
			case "c1": dialogue.init(); break;
			case "c2": break;
			case "c3": break;
			case "c4": break;
			}
		break;
		
		case INSIDE_LOCATION:
			switch(playerChoice) {
			case "c1": pickLocation(); break;
			case "c2": pickShop(); break;
			case "c3": pickNpc(); break;
			case "c4": openQuests(); break;
			}
		break;
		
		case INSIDE_SUBLOCATION:
			switch(playerChoice) {
			case "c1": goBack(); break;
			case "c2": pickNpcSub(); break;
			case "c3": break;
			case "c4": openQuests(); break;
			}
		break;
		
		case LOCATION_SELECTION:
			switch(playerChoice) {
			case "c1": exploreDungeon(); break;
			case "c2": pickExitLocation(); break;
			case "c3": pickSubLocation(); break;
			case "c4": goBack();  break;
			}
		break;
		
		case EXIT_LOCATION_SELECTION:
			Location.Id[] locations = new Location.Id[3];
			for(int i = 0; i < locations.length; i++) {
				try {
					locations[i] = loc.getExitLocation()[i];
				} catch (ArrayIndexOutOfBoundsException e) {
					locations[i] = null;
				}
			}
			
			switch(playerChoice) {
			case "c1": 
				try {
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).volSet(RPG_UI.uiVol);
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).play();
					changeLocation(locations[0], true);
				} catch (NullPointerException e) {} 
				break;
			case "c2": 
				try {
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).volSet(RPG_UI.uiVol);
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).play();
					changeLocation(locations[1], true);
				} catch (NullPointerException e) {} 
				break;
			case "c3": 
				try {
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).volSet(RPG_UI.uiVol);
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).play();
					changeLocation(locations[2], true);
				} catch (NullPointerException e) {}
				break;
			case "c4": 
				pickLocation(); 
				break;
			}
		break;
		
		case SUB_LOCATION_SELECTION:
			SubLocation.Id[] subLocations = new SubLocation.Id[3];
			for(int i = 0; i < subLocations.length; i++) {
				try {
					subLocations[i] = loc.getSubLocation()[i];
				} catch (ArrayIndexOutOfBoundsException e) {
					subLocations[i] = null;
				}
			}
			
			switch(playerChoice) {
			case "c1": 
				try {
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).volSet(RPG_UI.uiVol);
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).play();
					changeLocation(subLocations[0], true);
				} catch (NullPointerException e) {} 
				break;
			case "c2": 
				try {
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).volSet(RPG_UI.uiVol);
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).play();
					changeLocation(subLocations[1], true);
				} catch (NullPointerException e) {} 
				break;
			case "c3": 
				try {
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).volSet(RPG_UI.uiVol);
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).play();
					changeLocation(subLocations[2], true);
				} catch (NullPointerException e) {}
				break;
			case "c4": 
				pickLocation();
				break;
			}
		break;
		
		case SHOP_SELECTION:
			Shop.Id[] shops = new Shop.Id[3];
			for(int i = 0; i < shops.length; i++) {
				try {
					shops[i] = loc.getShop()[i];
				} catch (ArrayIndexOutOfBoundsException e) {
					shops[i] = null;
				}
			}
			
			switch(playerChoice) {
			case "c1":  
				try {
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).volSet(RPG_UI.uiVol);
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).play();
					shopPage = 1;
					enterShop(shops[0]);
				} catch (NullPointerException e) {} 
				break;
			case "c2": 
				try {
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).volSet(RPG_UI.uiVol);
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).play();
					shopPage = 1;
					enterShop(shops[1]);
				} catch (NullPointerException e) {} 
				break;
			case "c3":  
				try {
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).volSet(RPG_UI.uiVol);
					AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).play();
					shopPage = 1;
					enterShop(shops[2]);
				} catch (NullPointerException e) {} 
				break;
			case "c4": goBack(); break;
			}
		break;
		
		case NPC_SELECTION:
			Npc[] npcs = new Npc[3];
			for(int i = 0; i < npcs.length; i++) {
				try {
					npcs[i] = loc.getNpc()[i];
				} catch (ArrayIndexOutOfBoundsException e) {
					npcs[i] = null;
				}
			}
			switch(playerChoice) {
			case "c1": 
				try {
					npcs[0].talk(false);
				} catch (NullPointerException e) {
				} 
				break;
			case "c2": 
				try {
					npcs[1].talk(false);
				} catch (NullPointerException e) {
				} 
				break;
			case "c3": 
				try {
					npcs[2].talk(false);
				} catch (NullPointerException e) {
				}
				break;
			case "c4": 
				goBack();
				break;
			}
		break;
		
		case SUB_NPC_SELECTION:
			Npc[] subNpcs = new Npc[3];
			for(int i = 0; i < subNpcs.length; i++) {
				try {
					subNpcs[i] = subLoc.getNpc()[i];
				} catch (ArrayIndexOutOfBoundsException e) {
					subNpcs[i] = null;
				}
			}
			switch(playerChoice) {
			case "c1": 
				try {
					subNpcs[0].talk(true);
				} catch (NullPointerException e) {
				} 
				break;
			case "c2": 
				try {
					subNpcs[1].talk(true);
				} catch (NullPointerException e) {
				} 
				break;
			case "c3": 
				try {
					subNpcs[2].talk(true);
				} catch (NullPointerException e) {
				}
				break;
			case "c4": 
				goBackSub();
				break;
			}
		break;
		
		case DUNGEON_DEFAULT_SELECT_ACTION:
			switch(playerChoice) {
			case "c1": dungeon.exploreDungeon(); break;
			case "c2": break;
			case "c3": break;
			case "c4": dungeon.returnToLocation(); break;
			}
			break;
			
		case DUNGEON_LOST_CHEST:
			switch(playerChoice) {
			case "c1": dungeon.exploreDungeon(); break;
			case "c2": dungeon.openChest(); break;
			case "c3": break;
			case "c4": dungeon.returnToLocation(); break;
			}
			break;
			
		case DUNGEON_ENEMY_ENCOUNTER:
			switch(playerChoice) {
			case "c1": dungeon.exploreDungeon(); break;
			case "c2": dungeon.fightEnemy(); break;
			case "c3": break;
			case "c4": dungeon.returnToLocation(); break;
			}
			break;
			
		case DUNGEON_MINI_BOSS:
			switch(playerChoice) {
			case "c1": dungeon.exploreDungeon(); break;
			case "c2": dungeon.fightMimiBoss(); break;
			case "c3": break;
			case "c4": dungeon.returnToLocation(); break;
			}
			break;

		
		
		//FULL game methods
		case RUSTLING_BUSHES:
			switch(playerChoice) {
			case "c1": inspectBushes(); path = ChosenPath.PATH_B; break;
			case "c2": goToVillage(); path = ChosenPath.PATH_A; break;
			case "c3": break;
			case "c4": break;
			}
		break;
		
		case SHADOW_FIGURE:
			switch(playerChoice) {
			case "c1": followTheFigure(); break;
			case "c2": break;
			case "c3": break;
			case "c4": break;
			}
		break;
		
		
		case WEAPON_SELECTION:
			switch(playerChoice) {
			case "c1": weaponSelected(Item.Id.RUSTY_SWD); break;
			case "c2": weaponSelected(Item.Id.WOOD_SPR); break;
			case "c3": weaponSelected(Item.Id.WOOD_BOW); break;
			case "c4": weaponSelected(Item.Id.STICK); break;
			}
		break;
		
		case WHERE_FROM:
			switch(playerChoice) {
			case "c1": unknownOrigin(); break;
			case "c2": break;
			case "c3": break;
			case "c4": break;
			}
		break;
		
		}
		
	}
	
	static public void debugMode() {
		position = PlayerPosition.DEBUG;
		changeUi(uiName.MAIN_UI);
		changeLocation(Location.Id.WAGLI_FOREST);
		player.addItem(Item.Id.SMALL_HEALTH_POTION);
		player.addItem(Item.Id.SMALL_HEALTH_POTION);
		player.addItem(Item.Id.MEDIUM_HEALTH_POTION);
		player.addItem(Item.Id.MEDIUM_HEALTH_POTION);
		player.addItem(Item.Id.MEDIUM_HEALTH_POTION);
		player.addItem(Item.Id.MEDIUM_HEALTH_POTION);
		player.addItem(Item.Id.BIG_HEALTH_POTION);
		player.addItem(Item.Id.BIG_HEALTH_POTION);
		player.addItem(Item.Id.BIG_HEALTH_POTION);
		player.addItem(Item.Id.BIG_HEALTH_POTION);
		player.addItem(Item.Id.BIG_HEALTH_POTION);
		player.addItem(Item.Id.MEDIUM_HEALTH_POTION);
		player.addItem(Item.Id.MEDIUM_MANA_POTION);
		player.addItem(Item.Id.SMALL_MANA_POTION);
		player.addItem(Item.Id.SMALL_MANA_POTION);
		player.addItem(Item.Id.MEDIUM_MANA_POTION);
		player.addItem(Item.Id.MEDIUM_MANA_POTION);
		player.addItem(Item.Id.MEDIUM_HEALTH_POTION);
		player.addItem(Item.Id.MEDIUM_HEALTH_POTION);
		player.addItem(Item.Id.BIG_MANA_POTION);
		player.addItem(Item.Id.BIG_MANA_POTION);
		player.addItem(Item.Id.BIG_MANA_POTION);
		player.addItem(Item.Id.BIG_MANA_POTION);
		player.addItem(Item.Id.BIG_HEALTH_POTION);
		player.addItem(Item.Id.MEDIUM_MANA_POTION);
		player.addItem(Item.Id.WIZARD_STF);
		player.addItem(Item.Id.ELF_GRIMOIRE);
		player.addItem(Item.Id.IRON_SHORTSWD);
		player.addItem(Item.Id.BOTC);
		player.addItem(Item.Id.ASSASSIN_DAGGER);
		player.addItem(Item.Id.KOTAO);
		player.addItem(Item.Id.APP_STF);
		player.weapon = (Weapon)ItemManager.item.get(Item.Id.RUSTY_SWD);
		System.out.println(player.health);
		System.out.println(player.mana);
		player.health -= 50;
		player.mana = 0;
		System.out.println(player.health);
		System.out.println(player.mana);
		player.displayStats();
		
		dialogue = new Dialogue(
				new Npc[]{NpcManager.npc.get(NpcID.MINT_EVERGREEN)}, 
				new Speak[][] {
					{new Speak(Face.HAPPY, "Hello Player!"), new Speak(Face.HAPPY, "Time for a battle!"), new Speak(Face.DEFAULT, "")}
				},
				() -> {
					battle = new Battle(player, allEnemies.enemy.get(EnemyID.TREASURE_GOBLIN), allArea.area.get(Area.ID.WAGLI_FOREST), false,
							() -> {
								dialogue = new Dialogue(
										new Npc[] { NpcManager.npc.get(NpcID.MINT_EVERGREEN) },
										new Speak[][] { 
											{new Speak(Face.HAPPY, "Battle Over!"), new Speak(Face.HAPPY, "Check your quests")} 
										}, 
										() -> {
											player.activeQuest.add(QuestManager.quest.get(Quest.Id.TEST));
											changeLocation(Location.Id.WAGLI_FOREST);
										});
								dialogue.init();
							}
						);
					battle.init();
				}
		); 
		dialogue.init();
		
		
	}
	
	static public void showFaces(Npc npc, int i) {
		position = PlayerPosition.DEBUG;
		Face[] faces = {
			Face.DEFAULT,
			Face.HAPPY,
			Face.SAD,
			Face.ANGRY,
			Face.FEAR,
			Face.SMUG,
			Face.SMILE
		};
		x = i;
		if (x >= faces.length) {
			x = 0;
		}
		dialogue = new Dialogue(
				new Npc[]{npc}, 
				new Speak[][] {
					{new Speak(faces[x], "This is my " + faces[x] + " face"), new Speak(Face.DEFAULT, "")}
				},
				() -> {
					x++;
					showFaces(npc, x);
				}
		); 
		dialogue.init();
	}
	static public void changeLocation(SubLocation.Id location, boolean... isInside) {
		changeUi(uiName.MAIN_UI);
		currentSubLocation = location;
		SubLocation loc = LocationManager.subLocation.get(location);
		inSubLocation = true;
		
		
		backgroundImg.setIcon(new ImageIcon(new ImageIcon(loc.getImg()).getImage().getScaledInstance(bgSize[1], bgSize[0], Image.SCALE_DEFAULT)));
		
		button1.setEnabled(true);
		button2.setEnabled(true);
		button3.setEnabled(false);
		button4.setEnabled(true);
		
		button1.setText(NameFormatter.formatName("Go Back"));
		button2.setText("Talk"); 
		button3.setText("");
		button4.setText("Quests");
		position = PlayerPosition.INSIDE_SUBLOCATION;
		//System.out.println(currentLocation.getSubLocation()[0].getName());
		
		
		try {
			if (isInside[0] == true) {
				dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
						new Speak[][] { { new Speak(Face.DEFAULT, "You entered " + loc.getName()) } }, () -> {
							return;
						});
				dialogue.init();
			}
		} catch (ArrayIndexOutOfBoundsException r) {
			
		}
		
		QuestManager.questCheck();
	}
	
	static public void changeLocation(Location.Id location, boolean... isInside) {
		changeUi(uiName.MAIN_UI);
		
		currentLocation = location;
		Location loc = LocationManager.location.get(location);
		inSubLocation = false;
		
		backgroundImg.setIcon(new ImageIcon(new ImageIcon(loc.getImg()).getImage().getScaledInstance(bgSize[1], bgSize[0], Image.SCALE_DEFAULT)));
		
		button1.setEnabled(true);
		button2.setEnabled(true);
		button3.setEnabled(true);
		button4.setEnabled(true);
		
		button1.setText(NameFormatter.formatName("Walk Around"));
		button2.setText("Shop"); 
		button3.setText("Talk");
		button4.setText("Quests");
		position = PlayerPosition.INSIDE_LOCATION;
		//System.out.println(currentLocation.getSubLocation()[0].getName());
		
		QuestManager.questCheck();
		
		try {
			if (isInside[0] == true) {
				dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
						new Speak[][] { { new Speak(Face.DEFAULT, "You entered " + loc.getName()) } }, () -> {
							return;
						});
				dialogue.init();
			}
		} catch (ArrayIndexOutOfBoundsException r) {
			
		}
		
	}
	
	public void pickLocation() {
		position = PlayerPosition.LOCATION_SELECTION;
		
		button1.setEnabled(true);
		button2.setEnabled(true);
		button3.setEnabled(true);
		button4.setEnabled(true);
		
		button1.setText(NameFormatter.formatName("Explore"));
		button2.setText(NameFormatter.formatName("Exit Location")); 
		button3.setText("Wander");
		button4.setText("Back");
		
	}
	
	public void pickExitLocation() {
		
		position = PlayerPosition.EXIT_LOCATION_SELECTION;
		Location loc = LocationManager.location.get(currentLocation);
		Location[] locations = new Location[3];
		for(int i = 0; i < locations.length; i++) {
			try {
				locations[i] = LocationManager.location.get(loc.getExitLocation()[i]);
			} catch (ArrayIndexOutOfBoundsException e) {
				locations[i] = null;
			}
		}
		
		button1.setEnabled(true);
		button2.setEnabled(true);
		button3.setEnabled(true);
		button4.setEnabled(true);
		
		try {
			button1.setText(NameFormatter.formatName(locations[0].getName()));
		} catch (NullPointerException   e) {
			button1.setEnabled(false);
			button1.setText("");
		}
		
		try {
			button2.setText(NameFormatter.formatName(locations[1].getName()));
		} catch (NullPointerException   e) {
			button2.setEnabled(false);
			button2.setText("");
		}
		
		try {
			button3.setText(NameFormatter.formatName(locations[2].getName()));
		} catch (NullPointerException   e) {
			button3.setEnabled(false);
			button3.setText("");
		}
		
		button4.setText("Back");
		
	}
	
	public void pickSubLocation() {
		
		position = PlayerPosition.SUB_LOCATION_SELECTION;
		Location loc = LocationManager.location.get(currentLocation);
		Location[] locations = new Location[3];
		for(int i = 0; i < locations.length; i++) {
			try {
				locations[i] = LocationManager.subLocation.get(loc.getSubLocation()[i]);
			} catch (ArrayIndexOutOfBoundsException e) {
				locations[i] = null;
			}
		}
		
		button1.setEnabled(true);
		button2.setEnabled(true);
		button3.setEnabled(true);
		button4.setEnabled(true);
		
		try {
			button1.setText(NameFormatter.formatName(locations[0].getName()));
		} catch (NullPointerException   e) {
			button1.setEnabled(false);
			button1.setText("");
		}
		
		try {
			button2.setText(NameFormatter.formatName(locations[1].getName()));
		} catch (NullPointerException   e) {
			button2.setEnabled(false);
			button2.setText("");
		}
		
		try {
			button3.setText(NameFormatter.formatName(locations[2].getName()));
		} catch (NullPointerException   e) {
			button3.setEnabled(false);
			button3.setText("");
		}
		
		button4.setText("Back");
		
	}
	
	
	public void pickShop() {
		position = PlayerPosition.SHOP_SELECTION;
		Location loc = LocationManager.location.get(currentLocation);
		Shop[] shops = new Shop[3];
		for(int i = 0; i < shops.length; i++) {
			try {
				shops[i] = LocationManager.shop.get(loc.getShop()[i]);
			} catch (ArrayIndexOutOfBoundsException e) {
				shops[i] = null;
			}
		}
		
		button1.setEnabled(true);
		button2.setEnabled(true);
		button3.setEnabled(true);
		button4.setEnabled(true);
		
		try {
			button1.setText(NameFormatter.formatName(shops[0].getName()));
		} catch (NullPointerException   e) {
			button1.setEnabled(false);
			button1.setText("");
		}
		
		try {
			button2.setText(NameFormatter.formatName(shops[1].getName()));
		} catch (NullPointerException   e) {
			button2.setEnabled(false);
			button2.setText("");
		}
		
		try {
			button3.setText(NameFormatter.formatName(shops[2].getName()));
		} catch (NullPointerException   e) {
			button3.setEnabled(false);
			button3.setText("");
		}
		
		button4.setText("Back");
		
	}

	public void pickNpc() {
		position = PlayerPosition.NPC_SELECTION;
		Location loc = LocationManager.location.get(currentLocation);
		Npc[] npcs = new Npc[3];
		for(int i = 0; i < npcs.length; i++) {
			try {
				npcs[i] = loc.getNpc()[i];
			} catch (ArrayIndexOutOfBoundsException e) {
				npcs[i] = null;
			}
		}
		
		button1.setEnabled(true);
		button2.setEnabled(true);
		button3.setEnabled(true);
		button4.setEnabled(true);
		
		try {
			button1.setText(NameFormatter.formatName(npcs[0].getName()));
		} catch (NullPointerException  e) {
			button1.setEnabled(false);
			button1.setText("");
		}
		
		try {
			button2.setText(NameFormatter.formatName(npcs[1].getName()));
		} catch (NullPointerException  e) {
			button2.setEnabled(false);
			button2.setText("");
		}
		
		try {
			button3.setText(NameFormatter.formatName(npcs[2].getName()));
		} catch (NullPointerException  e) {
			button3.setEnabled(false);
			button3.setText("");
		}
		
		button4.setText("Back");
	}
	
	public void pickNpcSub() {
		position = PlayerPosition.SUB_NPC_SELECTION;
		Location loc = LocationManager.subLocation.get(currentSubLocation);
		Npc[] npcs = new Npc[3];
		for(int i = 0; i < npcs.length; i++) {
			try {
				npcs[i] = loc.getNpc()[i];
			} catch (ArrayIndexOutOfBoundsException e) {
				npcs[i] = null;
			}
		}
		
		button1.setEnabled(true);
		button2.setEnabled(true);
		button3.setEnabled(true);
		button4.setEnabled(true);
		
		try {
			button1.setText(NameFormatter.formatName(npcs[0].getName()));
		} catch (NullPointerException  e) {
			button1.setEnabled(false);
			button1.setText("");
		}
		
		try {
			button2.setText(NameFormatter.formatName(npcs[1].getName()));
		} catch (NullPointerException  e) {
			button2.setEnabled(false);
			button2.setText("");
		}
		
		try {
			button3.setText(NameFormatter.formatName(npcs[2].getName()));
		} catch (NullPointerException  e) {
			button3.setEnabled(false);
			button3.setText("");
		}
		
		button4.setText("Back");
	}
	
	public void exploreDungeon() {
		Location currentLoc = LocationManager.location.get(currentLocation);
		dungeon = new Dungeon(currentLoc.getArea()); 
		dungeon.init();
	}

	public void openQuests() {
		changeUi(uiName.QUEST_UI);
	}
	
	public void enterShop(Shop.Id id) {
		currentShop = id;
		changeUi(uiName.SHOP_UI);
		shopItemImage.setVisible(false);
		shopItemName.setVisible(false);
		shopItemDescription.setVisible(false);
		shopBuyButton.setVisible(false);
		shopCurrentGold.setVisible(true);
		JButton[] shopItems = {
				shopItemButton1,
				shopItemButton2,
				shopItemButton3,
				shopItemButton4,
				shopItemButton5,
				shopItemButton6,
		};
		JLabel[] shopPrices = {
				shopItemPrice1,
				shopItemPrice2,
				shopItemPrice3,
				shopItemPrice4,
				shopItemPrice5,
				shopItemPrice6,
		};
		
		Shop currentShop = LocationManager.shop.get(id);
		int[] itemButtonSize = new int[] {shopItemButton1.getHeight(), shopItemButton1.getWidth()};
		int[] itemPreviewSize = new int[] {shopItemImage.getHeight(), shopItemImage.getWidth()};
		int buttonNum = 0;
		int x = 0;
		x = shopPage == 1 ? x : x + (6 * (shopPage - 1));
		shopCurrentGold.setText("Gold: " + Integer.toString(player.gold) + "g");
		shopLabel.setText("<html><p style = 'text-wrap: wrap; text-align: center'>" + currentShop.getName() + "</p></html>");
		for(int i = (0 + x); i < (6 * shopPage); i++) {
			try {
				System.out.println(i);
				shopItems[buttonNum].setIcon(new ImageIcon(new ImageIcon(currentShop.shopItems.get(i).imagePath).getImage().getScaledInstance(itemButtonSize[1], itemButtonSize[0], Image.SCALE_DEFAULT)));
				shopPrices[buttonNum].setText(Integer.toString(currentShop.shopPrices.get(i)) + "g");
				shopItems[buttonNum].setVisible(true);
				shopPrices[buttonNum].setVisible(true);
			} catch (IndexOutOfBoundsException e) {
				shopItems[buttonNum].setIcon(null);
				shopPrices[buttonNum].setText("");
				shopItems[buttonNum].setVisible(false);
				shopPrices[buttonNum].setVisible(false);
			}
			buttonNum++;
		}
	}
	
	public void previewSkill(Skill.ID id) {
		skillImage.setVisible(true);
		skillName.setVisible(true);
		skillDescription.setVisible(true);
		skillUnlockButton.setVisible(true);
		previewSkill = SkillManager.skills.get(id);
		skillImage.setIcon(new ImageIcon(new ImageIcon(previewSkill.imagePath).getImage().getScaledInstance(60, 60, Image.SCALE_DEFAULT)));
		skillName.setText(previewSkill.name);
		skillDescription.setText("Cost: " + previewSkill.cost + " Skill Points");
		for (int i = 0; i < previewSkill.buff.length; i ++) {
			switch (previewSkill.buff[i]) {
			case ATTACK:
				skillDescription.append("\nAttack: +" + previewSkill.buffAmount[i]);
				break;
			case DEFENSE:
				skillDescription.append("\nAttack: +" + previewSkill.buffAmount[i]);
				break;
			case SPEED:
				skillDescription.append("\nAttack: +" + previewSkill.buffAmount[i]);
				break;
			case NONE:
				skillDescription.append("");
				break;
			}
		}
	}
	
	static public void goBack() {
		npcImage.setIcon(null);
		nameBox.setText("");
		changeLocation(currentLocation); 
	}
	
	static public void goBackSub() {
		npcImage.setIcon(null);
		nameBox.setText("");
		changeLocation(currentSubLocation); 
	}
	
	static public void enemyEncounter(Enemy enemy) {
		position = PlayerPosition.BATTLE;
		activeEnemy= enemy;	
		enemy.displayStats();
		enemyPanel.setVisible(true);
		statPanel.setVisible(true);
		enemyHealthBar.setVisible(true);
		enemyHealth.setVisible(true);
		enemyName.setVisible(true);
		enemyImage.setIcon(new ImageIcon(new ImageIcon(enemy.image).getImage().getScaledInstance(35, 35, Image.SCALE_DEFAULT)));
		npcImage.setIcon(new ImageIcon(new ImageIcon(enemy.image).getImage().getScaledInstance(npcBoxSize[1], npcBoxSize[0], Image.SCALE_DEFAULT)));
		
		button2.setEnabled(true);
		button3.setEnabled(true);
		button4.setEnabled(true);
		
		button1.setText("Attack");
		button2.setText("Defend"); 
		button3.setText("Bag");
		button4.setText("Run");
		
		if(demoMode) {
			button3.setEnabled(false);
			button4.setEnabled(false);
		}
		
		prepareText("Enemy " + enemy.name + " has challenged you on a battle!");
		
	}
	
	public void pickAttack() {
		position = PlayerPosition.ASK_ATTACK;
		//System.out.println(NameFormatter.formatName(player.weapon.attacks[0].name));
		//System.out.println(NameFormatter.formatName(player.weapon.attacks[1].name));
		
		button1.setText(NameFormatter.formatName(player.weapon.attacks[0].name));
		button2.setText(NameFormatter.formatName(player.weapon.attacks[1].name)); 
		//CHANGE TO player.weapon.attacks[2].name
		button3.setText("");
		button4.setText("Back");
		
		button4.setEnabled(true);
	}
	
	static public void back() {
		position = PlayerPosition.BATTLE;
		
		button1.setText("Attack");
		button2.setText("Defend"); 
		button3.setText("Bag");
		button4.setText("Run");
		
		if(demoMode) {
			button3.setEnabled(false);
			button4.setEnabled(false);
		}
	}
	
	public void openBag() {
		changeUi(uiName.INVENTORY_UI);
	}

	public void playerRun() {
		if (battle.canRun) {
			
		}else {
			JPanel contentPane = new JPanel();
			JLabel lblNewLabel = new JLabel("Cannot Run!");
			lblNewLabel.setFont(new Font("Nirmala UI", Font.BOLD, 25));
			lblNewLabel.setForeground(new Color(255, 255, 255));
			lblNewLabel.setBounds(45, 38, 184, 72);
			contentPane.add(lblNewLabel);
			JOptionPane.showMessageDialog(lblNewLabel, "You cannot run away from this battle!", "Cannot Run Away!", JOptionPane.ERROR_MESSAGE);
		}
	}
	
	static public void previewItem(int num) {
		itemImage.setVisible(true);
		inventoryItemName.setVisible(true);
		inventoryUseButton.setVisible(true);
		inventoryDiscardButton.setVisible(true);
		inventoryItemInfo.setVisible(true);
		
		previewItem = player.bag.get(num);
		previewNum = num;
		itemImage.setIcon(new ImageIcon(new ImageIcon(previewItem.imagePath).getImage().getScaledInstance(150, 150, Image.SCALE_DEFAULT)));
		inventoryItemName.setText(previewItem.name);
		
		switch(previewItem.getType()) {
		case WEAPON:
			Weapon weapon = (Weapon)previewItem;
			inventoryUseButton.setText("EQUIP");
			inventoryItemInfo.setText("Type: Weapon \nElement: " + weapon.element + "\nDamage: " + weapon.damage);
			break;
		case EQUIPMENT:
			inventoryUseButton.setText("EQUIP");
			break;
		case POTION:
			Potion potion = (Potion)previewItem;
			inventoryUseButton.setText("USE");
			switch (potion.potType) {
			case HEALTH:
				inventoryItemInfo.setText("Type: Potion \nEffect: +" + potion.effectAmount + " HP");
				break;
			case MANA:
				inventoryItemInfo.setText("Type: Potion \nEffect: +" + potion.effectAmount + " Mana");
				break;
			}
			break;
		case ORB:
			ElementalOrb orb = (ElementalOrb)previewItem;
			inventoryUseButton.setText("FUSE");
			inventoryItemInfo.setText("Type: Elemental Orb \nElement: " + orb.element + "\nDamage Buff: +" + orb.element.getAtkBuff() + "\nSpeed Buff: +" + orb.element.getSpeedBuff());
			break;
		}
	}
	
	static public void shopPreviewItem(int num) {
		shopItemImage.setVisible(true);
		shopItemName.setVisible(true);
		shopItemDescription.setVisible(true);
		shopBuyButton.setVisible(true);
		Shop activeShop = LocationManager.shop.get(currentShop);
		previewItem = activeShop.shopItems.get(num);
		shopItemImage.setIcon(new ImageIcon(new ImageIcon(previewItem.imagePath).getImage().getScaledInstance(160, 160, Image.SCALE_DEFAULT)));
		shopItemName.setText(previewItem.name);
		
		switch(previewItem.getType()) {
		case WEAPON:
			Weapon weapon = (Weapon)previewItem;
			shopItemDescription.setText("Type: Weapon \nDamage: " + weapon.damage);
			break;
		case EQUIPMENT:
			break;
		case POTION:
			Potion potion = (Potion)previewItem;
			switch (potion.potType) {
			case HEALTH:
				shopItemDescription.setText("Type: Potion \nEffect: +" + potion.effectAmount + " HP");
				break;
			case MANA:
				shopItemDescription.setText("Type: Potion \nEffect: +" + potion.effectAmount + " Mana");
				break;
			}
			break;
		case ORB:
			ElementalOrb orb = (ElementalOrb)previewItem;
			shopItemDescription.setText("Type: Elemental Orb \nElement: " + orb.element + "\nDamage Buff: +" + orb.element.getAtkBuff() + "\nSpeed Buff: +" + orb.element.getSpeedBuff());
			break;
		}
		
	}
	
	static public void continueButton() {
		button2.setText("");
		button3.setText("");
		button4.setText("");
		
		button2.setEnabled(false);
		button3.setEnabled(false);
		button4.setEnabled(false);
		
		button1.setText("Continue");
		
		dungeonButton2.setText("");
		dungeonButton3.setText("");
		dungeonButton4.setText("");
		
		dungeonButton2.setEnabled(false);
		dungeonButton3.setEnabled(false);
		dungeonButton4.setEnabled(false);
		
		dungeonButton1.setText("Continue");
		System.out.println("Continue");
	}
	
	static public void selectAction(PlayerPosition pos, Speak question, String btn1, String btn2, String btn3, String btn4) {
		boolean isButtonSet = false;
		position = pos;
		System.out.println(position);
		
		do {

			button1.setEnabled(true);
			button2.setEnabled(true);
			button3.setEnabled(true);
			button4.setEnabled(true);
			
			if(btn1 == "") {
				button1.setEnabled(false);
			}
			if(btn2 == "") {
				button2.setEnabled(false);
			}
			if(btn3 == "") {
				button3.setEnabled(false);
			}
			if(btn4 == "") {
				button4.setEnabled(false);
			}
			
			button1.setText(NameFormatter.formatName(btn1));
			button2.setText(NameFormatter.formatName(btn2));
			button3.setText(NameFormatter.formatName(btn3));
			button4.setText(NameFormatter.formatName(btn4));
			isButtonSet = true;
			System.out.println("Button set");
		}while(!isButtonSet);
		
		dialogue = new Dialogue(new Npc[]{NpcManager.npc.get(NpcID.BLANK)}, new Speak[][] {{question}});
		dialogue.init();
		
	}
	
	static public void selectDungeonAction(PlayerPosition pos, Speak question, String btn1, String btn2, String btn3, String btn4) {
		boolean isButtonSet = false;
		position = pos;
		System.out.println(position);
		dialogue = new Dialogue(new Npc[]{NpcManager.npc.get(NpcID.BLANK)}, new Speak[][] {{question}});
		dialogue.init();

		dungeonButton1.setEnabled(true);
		dungeonButton2.setEnabled(true);
		dungeonButton3.setEnabled(true);
		dungeonButton4.setEnabled(true);

		if(btn1 == "") {
			dungeonButton1.setEnabled(false);
		}
		if(btn2 == "") {
			dungeonButton2.setEnabled(false);
		}
		if(btn3 == "") {
			dungeonButton3.setEnabled(false);
		}
		if(btn4 == "") {
			dungeonButton4.setEnabled(false);
		}

		dungeonButton1.setText(btn1);
		dungeonButton2.setText(btn2);
		dungeonButton3.setText(btn3);
		dungeonButton4.setText(btn4);

	}
	
	//FULL GAME Methods
	public void journeyStart() {
		position = PlayerPosition.JOURNEY_START;
		
		// add an extra blank text to dialogue because it skips the last string 
		dialogue = new Dialogue(
				new Npc[]{NpcManager.npc.get(NpcID.BLANK)}, 
				new Speak[][] {
					{new Speak(Face.DEFAULT, "You wake up in a dense forest...."), new Speak(Face.DEFAULT, "The air is thick and the scent of the earth fills the air around you."), new Speak(Face.DEFAULT, "As you look around the area, you see a faint silhouette of a village."), new Speak(Face.DEFAULT, "Before you could take another step, you hear rustlings from the bushes around you."),new Speak(Face.DEFAULT, "")}
				},
				() -> {
					selectAction(PlayerPosition.RUSTLING_BUSHES, new Speak(Face.DEFAULT, "What do you do?"), "Inspect Bushes", "Go to Village", "", "");
				}
		);
		dialogue.init();
		//continueButton();
	}
	
	static public void inspectBushes() {
		
		dialogue = new Dialogue(
				new Npc[]{NpcManager.npc.get(NpcID.BLANK)}, 
				new Speak[][] {
					{new Speak(Face.DEFAULT, "You inspect the bushes...."), new Speak(Face.DEFAULT, "As you look around the bushes, you find four skeletons sitting near each other."), new Speak(Face.DEFAULT, "Each person is holding a different weapon"), new Speak(Face.DEFAULT, "")}
				}, 
				RPG_UI::weaponSelect); 
		dialogue.init();
		
	}
	
	public void goToVillage() {
		dialogue = new Dialogue(
				new Npc[]{NpcManager.npc.get(NpcID.BLANK), NpcManager.npc.get(NpcID.OMINOUS_MAN), NpcManager.npc.get(NpcID.BLANK)}, 
				new Speak[][] {
					{new Speak(Face.DEFAULT, "You ignored the rustlings and continued to follow the path."), new Speak(Face.DEFAULT, "As you walked down the path towards the village an ominous shadow figure appears in front of you."), new Speak(Face.DEFAULT, "It stares at you with its glowing eyes....")},
					{new Speak(Face.DEFAULT, "...")},
					{new Speak(Face.DEFAULT, "The ominous figure then disappears into the bushes..."),new Speak(Face.DEFAULT, "")}
				}, 
				() -> {
					selectAction(PlayerPosition.SHADOW_FIGURE, new Speak(Face.DEFAULT, "What do you do?"), "Follow it", "", "", "");
				}
		); 
		dialogue.init();
				
	}
	
	public void followTheFigure() {
		//change to going in bushes
		backgroundImg.setIcon(new ImageIcon(new ImageIcon("resource/images/WagliForest.png").getImage().getScaledInstance(bgSize[1], bgSize[0], Image.SCALE_DEFAULT)));
		dialogue = new Dialogue(
				new Npc[]{NpcManager.npc.get(NpcID.BLANK)}, 
				new Speak[][] {
					{new Speak(Face.DEFAULT, "You followed the figure in the bushes..."), new Speak(Face.DEFAULT, "")}
				}, 
				() -> {
					//change to omnimous man weapon selection
					backgroundImg.setIcon(new ImageIcon(new ImageIcon("resource/images/WagliForest.png").getImage().getScaledInstance(625, 175, Image.SCALE_DEFAULT)));
					dialogue = new Dialogue(
							new Npc[]{NpcManager.npc.get(NpcID.BLANK), NpcManager.npc.get(NpcID.OMINOUS_MAN), NpcManager.npc.get(NpcID.BLANK)}, 
							new Speak[][] {
								{new Speak(Face.DEFAULT, "As you go through the bushes, you see the ominous figure sitting on a large rock."), new Speak(Face.DEFAULT, "On the ground are four different weapons")},
								{new Speak(Face.DEFAULT, "..."), new Speak(Face.DEFAULT, "Pick one"), new Speak(Face.DEFAULT, "")}
							}, 
							() -> {
								weaponSelect();	
							}
					); 
					dialogue.init();
							
				}
		); 
		dialogue.init();
				
	}
	
	static public void weaponSelect() {
		selectAction(PlayerPosition.WEAPON_SELECTION, new Speak(Face.DEFAULT, "What do you do?"), "Take Sword", "Take Spear", "Take Bow", "Take Stick");
	}
	
	public void weaponSelected(Item.Id weapon) {
		position = PlayerPosition.WEAPON_SELECTED;
		player.weapon = (Weapon)ItemManager.item.get(weapon);
		player.weapon.quantity++;
		dialogue = new Dialogue(
				new Npc[]{NpcManager.npc.get(NpcID.BLANK)}, 
				new Speak[][] {
					{new Speak(Face.DEFAULT, "You chose the " + player.weapon.name), new Speak(Face.DEFAULT, "")}
				}, 
				() -> {
					dialogue = new Dialogue(
							new Npc[]{NpcManager.npc.get(NpcID.BLANK)}, 
							new Speak[][] {
								{new Speak(Face.DEFAULT, "As you picked up the weapon, a Treasure Goblin appears from the bushes"), new Speak(Face.DEFAULT, "")}
							}, 
							() -> {
								battle = new Battle(player, allEnemies.enemy.get(EnemyID.TREASURE_GOBLIN), allArea.area.get(Area.ID.WAGLI_FOREST), false,
										() -> {
											followMe(path);
										}
									);
								battle.init();
								//enemyEncounter(allEnemies.enemy.get(EnemyID.TREASURE_GOBLIN));
							}
					); 
					dialogue.init();
				}
		); 
		dialogue.init();
	}
	
	public void followMe(ChosenPath path) {
		position = PlayerPosition.FIRST_ENCOUNTER_WON;
		if (path == ChosenPath.PATH_A) {
			dialogue = new Dialogue(
					new Npc[]{NpcManager.npc.get(NpcID.BLANK), NpcManager.npc.get(NpcID.OMINOUS_MAN)}, 
					new Speak[][] {
						{new Speak(Face.DEFAULT, "You defeated the treasure goblin"),new Speak(Face.DEFAULT, "You look at the Ominous Man")},
						{new Speak(Face.DEFAULT, "You got some potential"), new Speak(Face.DEFAULT, "Follow me, I have something to show you"), new Speak(Face.DEFAULT, "")}
					}, 
					() -> {
						loneCabin();
					}
			); 
			dialogue.init();
		}else if (path == ChosenPath.PATH_B) {
			dialogue = new Dialogue(
					new Npc[]{NpcManager.npc.get(NpcID.BLANK), NpcManager.npc.get(NpcID.OMINOUS_MAN)}, 
					new Speak[][] {
						{new Speak(Face.DEFAULT, "You defeated the treasure goblin"), new Speak(Face.DEFAULT, "As you loot its remains, a hooded shadow figure appears before you")},
						{new Speak(Face.DEFAULT, "..."), new Speak(Face.DEFAULT, "Impressive.. Follow me, I've got something for you"), new Speak(Face.DEFAULT, "")}
					}, 
					() -> {
						loneCabin();
					}
			); 
			dialogue.init();
		}
	}
	
	public void loneCabin() {
		position = PlayerPosition.LONE_CABIN;
		dialogue = new Dialogue(
				new Npc[]{NpcManager.npc.get(NpcID.BLANK), NpcManager.npc.get(NpcID.OMINOUS_MAN)}, 
				new Speak[][] {
					{new Speak(Face.DEFAULT, "You followed the Ominous Man through the woods."), new Speak(Face.DEFAULT, "As walked in the path, you see a stone house within the forest."), new Speak(Face.DEFAULT, "When you reached the stone house, the Ominious Man faces you.")},
					{new Speak(Face.DEFAULT, "I suppose I haven't introduced myself properly yet."), new Speak(Face.DEFAULT, " ")}
				}, 
				() -> {
					dialogue = new Dialogue(
							new Npc[]{NpcManager.npc.get(NpcID.BLANK), NpcManager.npc.get(NpcID.NEXXRIN)}, 
							new Speak[][] {
								{new Speak(Face.DEFAULT, "The OMinous Man takes off his hood...")},
								{new Speak(Face.DEFAULT, "My name is Nexxrin."), new Speak(Face.DEFAULT, "Now tell me, where are you from") ,new Speak(Face.DEFAULT, "")}
							}, 
							() -> {
								selectAction(PlayerPosition.WHERE_FROM, new Speak(Face.DEFAULT, "Where are you from?"), "I don't know...", "", "", "");
							}
					); 
					dialogue.init();
				}
		); 
		dialogue.init();
	}
	
	public void unknownOrigin() {
		dialogue = new Dialogue(
				new Npc[]{NpcManager.npc.get(NpcID.OMINOUS_MAN), NpcManager.npc.get(NpcID.BLANK), NpcManager.npc.get(NpcID.OMINOUS_MAN)}, 
				new Speak[][] {
					{new Speak(Face.DEFAULT, "I'm guessing you dont remember falling through the giant portal from the sky either..."), new Speak(Face.DEFAULT, "Anyway, I am trusting this orb to you."), new Speak(Face.DEFAULT, "This, is an Elemental Orb. You may use it to fuse your weapon and give it elemental powers")},
					{new Speak(Face.DEFAULT, "You received the Air Orb")},
					{new Speak(Face.DEFAULT, "Your on your own now, you can always vist me here."), new Speak(Face.DEFAULT, "If you want to head to the village, just follow the path we came from."), new Speak(Face.DEFAULT, "You can ask the local alchemist for help. "), new Speak(Face.DEFAULT, " ")}
				}, 
				() -> {
					player.addItem(Item.Id.AIR_ORB);
					player.addQuest(Quest.Id.GO_TO_VILLAGE, false);
					dialogue = new Dialogue(
							new Npc[]{NpcManager.npc.get(NpcID.BLANK)}, 
							new Speak[][] {
								{new Speak(Face.DEFAULT, "You may now wander around the land of Arcan!"), new Speak(Face.DEFAULT, " ")}
							}, 
							() -> {
								changeLocation(Location.Id.OM_CABIN);
							}
					); 
					dialogue.init();
 				}
		); 
		dialogue.init();
	}
	
	public void adventurBegins() {
		dialogue = new Dialogue(
				new Npc[]{NpcManager.npc.get(NpcID.BLANK)}, 
				new Speak[][] {
					{new Speak(Face.DEFAULT, "You may now wander around the land of Arcan!"), new Speak(Face.DEFAULT, " ")}
				}, 
				() -> {
					changeLocation(Location.Id.OM_CABIN);
				}
		); 
		dialogue.init();
	}
}

