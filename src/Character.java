import java.awt.Color;
import java.util.ArrayList;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

class Character {
	String name;
	int health, maxHealth, damage, mana, maxMana, speed, defense, level, xp, maxXp, gold;
	String image;
	Weapon weapon;
	boolean isDefeated;
	Debuff debuff;
	ArrayList<Item> bag;
	ArrayList<Quest> activeQuest;

	public Character(String name, int health, int attack, int speed, int mana, int defense, int level, String image){
		this.name = name;
		this.health = health;
		this.maxHealth = health;
		this.damage = attack;
		this.speed = speed;
		this.mana = mana;
		this.maxMana = mana;
		this.defense = defense;
		this.image = image;
		this.level = 1;
		this.xp = 0;
		this.gold = 0;
		this.debuff = new Debuff("", 0, Debuff.Type.NONE);
		this.debuff.apply(this, 0);
		this.bag = new ArrayList<Item>(); 
		this.activeQuest = new ArrayList<Quest>();
	}

	public void attack(Character character, int... i){}
	public void defend(Character character){}
	public void displayStats(){}

	public boolean checkDebuff() {
		if (this.debuff.duration > 0) {
			return true;
		}else {
			return false;
		}
	}

	public boolean isDefeated(){
		if (this.health <= 0){
			this.isDefeated = true;
		}else{
			this.isDefeated = false;
		}
		return isDefeated;
	}
}

class Player extends Character {
	boolean isDefending;
	int skillPoint;
	public Player(String name, int health, int attack, int speed, int mana, int defense, int level, Item weapon, String image){
		super(name, health, attack, speed, mana, defense, level, image);
		this.weapon = (Weapon)weapon;
		this.skillPoint = 0;
		this.isDefending = false;
	}

	public void damageEnemy(Character enemy, int i) {
		this.weapon.useAttack(i);
		return;
	}

	public void addItem(Item.Id itemId) {
		Item item = ItemManager.item.get(itemId);
		int bagSize = this.bag.size();
		if (bagSize == 0) {
			this.bag.add(item);
			item.quantity++;
		}else {
			for (int i = 0; i <= bagSize; i++) {
				if (i == bagSize - 1) {
					if(item == this.bag.get(i)) {
						item.quantity++;
						break;
					}else {
						this.bag.add(item);
						item.quantity++;
						break;
					}
				}else {
					if(item == this.bag.get(i)) {
						item.quantity++;
						break;
					}
				}



			}
		}
	}

	public void discardItem (Item item) {
		if (item.canBeDiscarded) {
			if (item.quantity == 1) {
				this.bag.remove(item);
				RPG_UI.itemImage.setVisible(false);
				RPG_UI.inventoryItemName.setVisible(false);
				RPG_UI.inventoryUseButton.setVisible(false);
				RPG_UI.inventoryDiscardButton.setVisible(false);
				RPG_UI.inventoryItemInfo.setVisible(false);
			}else{
				item.quantity--;
			}
		}else {
			JPanel contentPane = new JPanel();
			JLabel lblNewLabel = new JLabel("CANT");
			lblNewLabel.setFont(new Font("Nirmala UI", Font.BOLD, 25));
			lblNewLabel.setForeground(new Color(255, 255, 255));
			lblNewLabel.setBounds(45, 38, 184, 72);
			contentPane.add(lblNewLabel);
			JOptionPane.showMessageDialog(lblNewLabel, "You cannot discard this item!", "Discard Failed", JOptionPane.ERROR_MESSAGE);
		}
		RPG_UI.changeUi(uiName.INVENTORY_UI);

	}

	public void addQuest(Quest.Id id, boolean silent) {
		this.activeQuest.add(QuestManager.quest.get(id));
		
		if (!silent) {
			JPanel contentPane = new JPanel();
			JLabel lblNewLabel = new JLabel("NEW QUEST");
			lblNewLabel.setFont(new Font("Nirmala UI", Font.BOLD, 25));
			lblNewLabel.setForeground(new Color(255, 255, 255));
			lblNewLabel.setBounds(45, 38, 184, 72);
			contentPane.add(lblNewLabel);
			JOptionPane.showMessageDialog(lblNewLabel, "New quest has been added!", "New Quest", JOptionPane.INFORMATION_MESSAGE);
		}
	}
	

	public boolean hasEnoughMana(Attack atk) {
		if (this.mana >= atk.manaCost) {
			return true;
		}else {
			return false;
		}

	}

	public int askAttack() {
		return 0;
	}

	@Override
	public void attack(Character enemy, int... i){
		// i[0] is used because '...' turns data type into an array	
		Attack attack = this.weapon.attacks[i[0]];
		if (hasEnoughMana(attack)) {
			switch (attack.speed) {
			case FAST:
				attack.use(enemy);
				RPG_UI.prepareText(this.name + " attacked " + enemy.name + " with " + this.weapon.attacks[i[0]].name + "\n" + enemy.name + " attacked " + this.name);
				break;
			case NORMAL:
				if (this.speed > enemy.speed) {
					attack.use(enemy);
					RPG_UI.prepareText(this.name + " attacked " + enemy.name + " with " + this.weapon.attacks[i[0]].name + "\n" + enemy.name + " attacked " + this.name);
				}else {
					enemy.attack(this);
					attack.use(enemy);
					RPG_UI.prepareText(enemy.name + " attacked " + this.name + "\n" + this.name + " attacked " + enemy.name + " with " + this.weapon.attacks[i[0]].name);
					RPG_UI.battle.turn++;
				}
				break;
			case SLOW:
				enemy.attack(this);
				attack.use(enemy);
				RPG_UI.prepareText(enemy.name + " attacked " + this.name + "\n" + this.name + " attacked " + enemy.name + " with " + this.weapon.attacks[i[0]].name);
				RPG_UI.battle.turn++;
				break;
			}
			RPG_UI.battle.nextTurn();
		}else {
			RPG_UI.prepareText("You do not have enough mana to use this attack");
			RPG_UI.battle.playerTurn();
		}
		RPG_UI.back();


	}

	@Override
	public void defend(Character enemy){
		isDefending = true;

		int hitChance = (int)(this.speed * ((double)enemy.speed / 100));
		int randomNum = (int)(Math.random() * this.speed) + 1;
		int storedDmg = enemy.damage;
		enemy.damage = ((enemy.damage / this.defense) * enemy.damage);
		if (enemy.damage < 1) {
			enemy.damage = 1;
		}

		if (randomNum <= hitChance && randomNum != 0) {
			RPG_UI.prepareText(this.name + " prepared for an attack!" + "\n" + enemy.name + " attacked " + this.name);
			enemy.attack(this);
		}else {
			RPG_UI.prepareText(this.name + " prepared for an attack!" + "\n" + enemy.name + " missed!");
		}
		enemy.damage = storedDmg;
		RPG_UI.battle.turn++;
		RPG_UI.battle.nextTurn();
	}
	
	public void levelCheck() {
		if (xp >= getXpRequirement()) {
			levelUp();
		}
	}
	
	private int expRequirement = 0;
	private int lastNum;
	public void levelUp() {
		int damageBuff;
		int defenseBuff;
		int speedBuff;
		int healthBuff;
		int manaBuff;
		int lostHealth;
		int lostMana;
		
		level++;
		xp -= getXpRequirement();
		
		switch (this.level) {
		default:
			damageBuff = (int)(Math.ceil(damage * 0.02 ));
			defenseBuff = (int)(Math.ceil(defense * 0.05 ));
			speedBuff = (int)(Math.ceil(defense * 0.03 ));
			healthBuff = (int)(Math.ceil(maxHealth * 0.05 ));
			manaBuff = (int)(Math.ceil(maxMana * 0.05 ));
			lostHealth = maxHealth - health;
			lostMana = maxMana - mana;
			
			maxHealth += healthBuff;
			maxMana += manaBuff;
			health = maxHealth - lostHealth;
			mana = maxMana - lostMana;
			damage += damageBuff;
			defense += defenseBuff;
			speed += speedBuff;
			displayStats();
			break;
		}
		
		JPanel contentPane = new JPanel();
		JLabel lblNewLabel = new JLabel("LEVEL UP");
		lblNewLabel.setFont(new Font("Nirmala UI", Font.BOLD, 25));
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBounds(45, 38, 184, 72);
		contentPane.add(lblNewLabel);
		JOptionPane.showMessageDialog(lblNewLabel, "You leveled up to Lvl." + level +"!" + "\nHP +" + healthBuff  + "\nMANA +" + manaBuff  + "\nDMG +" + damageBuff  + "\nDEF +" + defenseBuff  + "\nSPD +" + speedBuff , "Level Up", JOptionPane.INFORMATION_MESSAGE);
		int storeNum = lastNum;
		lastNum = expRequirement;
		expRequirement += storeNum;
		levelCheck();
		displayStats();
		System.out.println("lvlreq " + expRequirement);
		System.out.println("last num " + lastNum);
	}
	
	
	public int getXpRequirement() {
		
		switch (this.level) {
		case 1:
			expRequirement = 10;
			break;
		case 2:
			expRequirement = 30;
			break;
		default:
			break;
		}

		return expRequirement;
	}		

	@Override
	public void displayStats() {
		RPG_UI.playerName.setText(this.name);
		RPG_UI.playerGold.setText("Gold: " + this.gold + "g");
		if (this.health < 0){
			this.health = 0;
		}
		double calcHp = (double) this.health / this.maxHealth;
		double hpPercent = (calcHp * 100);
		RPG_UI.playerHealth.setText("HP");
		RPG_UI.playerHealthBar.setValue((int)hpPercent);

		if (this.mana < 0){
			this.mana = 0;
		}
		double calcMana = (double) this.mana / this.maxMana;
		double manaPercent = (calcMana * 100);
		RPG_UI.playerMana.setText("Mana");
		RPG_UI.playerManaBar.setValue((int)manaPercent);

		if (this.xp < 0){
			this.xp = 0;
		}
		maxXp = this.getXpRequirement();
		double calcXp = (double) this.xp / this.maxXp;
		double xpPercent = (calcXp * 100);
		RPG_UI.playerLevel.setText("Lvl." + this.level);
		RPG_UI.playerLvlBar.setValue((int)xpPercent);

	}


}

class Enemy extends Character {
	int xp;
	Debuff.Type attackDebuff;
	public Enemy(String name, int health, int attack, int defense, int speed, int gold ,int xp, Debuff.Type debuff, String image){
		super(name, health, attack, speed, 0, defense, 0, image);
		this.attackDebuff = debuff;
		this.xp = xp;
		this.gold = gold;
	}

	@Override
	public void attack(Character enemyPlayer, int... i){
		Player player = (Player)enemyPlayer;
		if (!player.isDefending) {
			int rndmNum = (int)(Math.random() * (12 - 1)) + 1;
			if (rndmNum < 4) {
				player.debuff = DebuffManager.debuffs.get(this.attackDebuff);
				player.debuff.apply(player, rndmNum);
			}
		}
		player.health -= this.damage;
		player.displayStats();
	}

	@Override
	public void displayStats() {
		RPG_UI.enemyName.setText(this.name);
		if (this.health < 0){
			this.health = 0;
		}
		double calcHp = (double) this.health / this.maxHealth;
		double hpPercent = (calcHp * 100);
		RPG_UI.enemyHealth.setText("HP");
		RPG_UI.enemyHealthBar.setValue((int)hpPercent);
	}
}

class Npc extends Character {
	String[] image;
	String expression;
	Speak[][] dialogues;
	public Npc(String name, String[] image, Speak[][] dialogues){
		super(name, 0, 0, 0, 0, 0, 0, "");
		this.image = image;
		this.dialogues = dialogues;
	}

	public void talk(boolean... inSub) {
		int dialogueNum = (int)(Math.random() * (dialogues.length - 1)) + 1;
		RPG_UI.dialogue = new Dialogue(
				new Npc[]{this}, 
				new Speak[][] {
					dialogues[dialogueNum]
				}, 
				() -> {
					if(inSub[0])
						RPG_UI.goBackSub();
					else
						RPG_UI.goBack();
				}
				); 
		RPG_UI.dialogue.init();
	}

	public String getName() {
		return name;
	}

	public void changeFace(Face face) {
		try {
			switch(face) {
			case Face.DEFAULT:
				if (expression == "") {
					expression = "EMPTY";
				}
				else {
					expression = image[0];
				}
				break;
			case Face.HAPPY:
				if (expression == "") {
					expression = "EMPTY";
				}
				else {
					expression = image[1];
				}
				break;
			case Face.SAD:
				if (expression == "") {
					expression = "EMPTY";
				}
				else {
					expression = image[2];
				}
				break;
			case Face.ANGRY:
				if (expression == "") {
					expression = "EMPTY";
				}
				else {
					expression = image[3];
				}
				break;
			case Face.FEAR:
				if (expression == "") {
					expression = "EMPTY";
				}
				else {
					expression = image[4];
				}
				break;
			case Face.SMUG:
				if (expression == "") {
					expression = "EMPTY";
				}
				else {
					expression = image[5];
				}
				break;
			case Face.SMILE:
				if (expression == "") {
					expression = "EMPTY";
				}
				else {
					expression = image[6];
				}			break;
			}
		}catch(ArrayIndexOutOfBoundsException e) {
			expression = " ";
			System.out.println("Catch!");
		}
	}
}
