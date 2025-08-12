import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Battle{
	public enum Winner{
		PLAYER,
		ENEMY
	}
	double turn;
	int storredEnemyHp;
	Player player;
	Enemy enemy;
	Area area;
	Winner winner;
	uiName storedUi;
	CallFunction[] nextPosition;
	static int chosenAttack;
	boolean canRun;
	
	
	public Battle(Player player, Enemy enemy, Area area, boolean canRun, CallFunction... nextPosition){
		this.turn = 0;
		this.player = player;
		this.enemy = enemy;
		this.storredEnemyHp = enemy.health;
		this.area = area;
		this.canRun = canRun;
		this.nextPosition = nextPosition;
		if (this.player.weapon.element == this.area.element) {
			this.player.weapon.bonusDamage += this.area.buffAmount;
		}
	}
	public void init(){
		storedUi = RPG_UI.currentUi;
		RPG_UI.changeUi(uiName.BATTLE_UI);
		RPG_UI.statInventoryButton.setVisible(false);
		RPG_UI.statSkillButton.setVisible(false);
		RPG_UI.statSaveButton.setVisible(false);
		player.displayStats();
		enemy.displayStats();
		if (turn == 0) {
			RPG_UI.enemyEncounter(enemy);
			RPG_UI.backgroundImg.setIcon(new ImageIcon(new ImageIcon(area.imagePath).getImage().getScaledInstance(RPG_UI.bgSize[1], RPG_UI.bgSize[0], Image.SCALE_DEFAULT)));
		}
		nextTurn();
		
		//setWinner(winner);
		
		/*
		turn++;
		if (turn % 2 == 0) {
			if (enemy.debuff.duration <= 0) {
				enemyTurn();
			}else {
				player.debuff.tick();
				enemyTurn();
			}
			
		}else {
			if (player.debuff.duration <= 0) {
				playerTurn();
			}else {
				player.debuff.tick();
				playerTurn();
			}
			
		}
		*/
			
	}
	
	public void nextTurn() {
		turn++;
		if (turn % 2 != 0) {
			System.out.println("PLayer Turn");
			playerTurn();
			winner = enemy.isDefeated() ? Winner.PLAYER : null;
		}else {
			System.out.println("Enemy Turn");
			enemyTurn();
			winner = player.isDefeated() ? Winner.ENEMY : null;
		}
	}
	
	static public boolean canContinue() {
		if (chosenAttack < 0)
			return false;
		else
			return true;
	}
	
	public void playerTurn() {
		if (!player.isDefeated()) {
			if (player.checkDebuff()) {
				player.debuff.tick();
				RPG_UI.prepareText(enemy.name + " attacked " + player.name + "\n" + player.name + " is " + player.debuff.applyMessage + "\n" + player.name + player.debuff.tickMessage);
				if (player.isDefeated) {
					setWinner(Winner.ENEMY);
				}
			}
			chosenAttack = -1;
		}else {
			
		}
	}
	
	public void playerTurnAttack() {
		player.attack(enemy, chosenAttack);
		enemy.displayStats();
		if (enemy.isDefeated) {
			setWinner(Winner.PLAYER);
			return;
		}
		
	}
	
	public void enemyTurn() {
		if (enemy.checkDebuff()) {
			enemy.debuff.tick();
		}
		enemy.attack(player);
		if (player.isDefeated) {
			setWinner(Winner.ENEMY);
			return;
		}
		nextTurn();
	}
	
	public void setWinner(Winner winner) {
		switch (winner) {
		case PLAYER:
			RPG_UI.enemyHealthBar.setVisible(false);
			RPG_UI.enemyHealth.setVisible(false);
			RPG_UI.enemyName.setVisible(false);
			RPG_UI.enemyImage.setIcon(null);
			player.gold += enemy.gold;
			player.xp += enemy.xp;
			player.displayStats();
			RPG_UI.dialogue = new Dialogue(
					new Npc[]{NpcManager.npc.get(NpcID.BLANK)}, 
					new Speak[][] {
						{new Speak(Face.DEFAULT, player.name + " has defeated enemy " + enemy.name + "\n" + player.name + " gained " + enemy.xp + "xp, and " + enemy.gold + "g"),new Speak(Face.DEFAULT, "")}
					},
					() -> {
						nextPosition[0].execute();
						RPG_UI.changeUi(storedUi);
						if (!RPG_UI.inDungeon) {
							RPG_UI.statInventoryButton.setVisible(true);
							RPG_UI.statSkillButton.setVisible(true);
							RPG_UI.statSaveButton.setVisible(true);
						}
					}
			);
			RPG_UI.dialogue.init();
			break;
		case ENEMY:
			RPG_UI.prepareText(enemy.name + " has killed " + player.name);
			JPanel contentPane = new JPanel();
			JLabel lblNewLabel = new JLabel("DEAD");
			lblNewLabel.setFont(new Font("Nirmala UI", Font.BOLD, 25));
			lblNewLabel.setForeground(new Color(255, 255, 255));
			lblNewLabel.setBounds(45, 38, 184, 72);
			contentPane.add(lblNewLabel);
			JOptionPane.showMessageDialog(lblNewLabel, "You have died! GAME OVER!", "GAME OVER!", JOptionPane.INFORMATION_MESSAGE);
			//RPG_UI.startGame(PlayerPosition.WELCOME);
			break;
		}
		
		//DEMO Stuff
		if (RPG_UI.demoMode && RPG_UI.firstEncounter) {
			RPG_UI.position = PlayerPosition.DEMO_FIRST_WIN;
			System.out.print(RPG_UI.position);
		}else if (RPG_UI.demoMode && RPG_UI.secondEncounter) {
			RPG_UI.position = PlayerPosition.DEMO_SECOND_WIN;
		}
		
		enemy.health = storredEnemyHp;
		player.levelCheck();
	}
}