import java.awt.Image;

import javax.swing.ImageIcon;

public class Dungeon {
	public enum id{
		
	}
	static Area area;
	static int dungeonLevel,
		difficulty;
	
	public Dungeon(Area area) {
		this.area = area;
		this.dungeonLevel = 0;
		this.difficulty = 0;
	}
	
	public void init() {
		RPG_UI.inDungeon = true;
		RPG_UI.position = PlayerPosition.IN_DUNGEON;
		RPG_UI.changeUi(uiName.DUNGEON_UI);
		RPG_UI.backgroundImg.setIcon(new ImageIcon(new ImageIcon(area.imagePath).getImage().getScaledInstance(RPG_UI.bgSize[1], RPG_UI.bgSize[0], Image.SCALE_DEFAULT)));
		RPG_UI.dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
				new Speak[][] { { new Speak(Face.DEFAULT, "You vetured into the wilderness "), new Speak(Face.DEFAULT, " ") } }, () -> {
					RPG_UI.changeUi(uiName.DUNGEON_UI);
					exploreDungeon();
				});
		RPG_UI.dialogue.init();
	}
	
	static public void exploreDungeon() {
		AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).volSet(RPG_UI.uiVol);
		AudioManager.audio.get(Audio.Id.CHANGE_LOCATION).play();
		
		dungeonLevel++;
		RPG_UI.changeUi(uiName.DUNGEON_UI);
		RPG_UI.dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
				new Speak[][] { { new Speak(Face.DEFAULT, "You are " + dungeonLevel + " levels deep into the dungeon"), new Speak(Face.DEFAULT, " ") } }, 
				() -> {
					int rndmNum = (int)(Math.random() * (12 - 1)) + 1;
					System.out.println(rndmNum);
					
					switch (rndmNum) {
					case 11, 12:
						RPG_UI.dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
								new Speak[][] { { new Speak(Face.DEFAULT, "You stumble across a lost chest!"), new Speak(Face.DEFAULT, " ") } }, 
								() -> {
									RPG_UI.selectDungeonAction(PlayerPosition.DUNGEON_LOST_CHEST, new Speak(Face.DEFAULT, "What do you do?"), "Continue Exploring", "Open Chest", "", "Go Back");
								});
						RPG_UI.dialogue.init();
						break;
					case 10:
						RPG_UI.dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
								new Speak[][] { { new Speak(Face.DEFAULT, "While exploring you see a powerful enemy in the distance"), new Speak(Face.DEFAULT, " ") } }, 
								() -> {
									RPG_UI.selectDungeonAction(PlayerPosition.DUNGEON_MINI_BOSS, new Speak(Face.DEFAULT, "What do you do?"), "Continue Exploring", "Fight Enemy", "", "Go Back");
								});
						RPG_UI.dialogue.init();
						break;
					case 9, 8, 7, 6, 5:
						RPG_UI.dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
								new Speak[][] { { new Speak(Face.DEFAULT, "You see an enemy in the distance"), new Speak(Face.DEFAULT, " ") } }, 
								() -> {
									RPG_UI.selectDungeonAction(PlayerPosition.DUNGEON_ENEMY_ENCOUNTER, new Speak(Face.DEFAULT, "What do you do?"), "Continue Exploring", "Fight Enemy", "", "Go Back");
								});
						RPG_UI.dialogue.init();
						break;
					default:
						RPG_UI.dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
								new Speak[][] { { new Speak(Face.DEFAULT, "You stumble across nothing..."), new Speak(Face.DEFAULT, " ") } }, 
								() -> {
									RPG_UI.selectDungeonAction(PlayerPosition.DUNGEON_DEFAULT_SELECT_ACTION, new Speak(Face.DEFAULT, "What do you do?"), "Continue Exploring", "Do Nothing", "", "Go Back");
								});
						RPG_UI.dialogue.init();
						
						break;
					}
					
					
				});
		RPG_UI.dialogue.init();
	}
	
	static public void openChest() {
		int rndmNum = (int)(Math.random() * (4 - 1)) + 1;
		if (rndmNum == 4) {
			RPG_UI.dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
					new Speak[][] { { new Speak(Face.DEFAULT, "You opened the chest..."), new Speak(Face.DEFAULT, "It was a mimic!"), new Speak(Face.DEFAULT, " ") } }, 
					() -> {
						RPG_UI.battle = new Battle(RPG_UI.player, EnemyManager.enemy.get(EnemyID.CHEST_MIMIC), area, true	,
								() -> {
									exploreDungeon();
								}
							);
						RPG_UI.battle.init();
					});
			RPG_UI.dialogue.init();
		}else {
			int chestGold =  (int)(Math.random() * (200 - 1)) + 25;
			RPG_UI.dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
					new Speak[][] { { new Speak(Face.DEFAULT, "You opened the chest..."), new Speak(Face.DEFAULT, "It contained " + chestGold + "g!"), new Speak(Face.DEFAULT, " ") } }, 
					() -> {
						RPG_UI.player.gold += chestGold;
						exploreDungeon();
					});
			RPG_UI.dialogue.init();
		}
	}
	
	static public void fightEnemy() {
		int randomEnemyNum = (int)(Math.random() * (area.enemies.length - 1)) + 1;
		RPG_UI.battle = new Battle(RPG_UI.player, area.enemies[randomEnemyNum], area, true	,
				() -> {
					RPG_UI.changeUi(uiName.DUNGEON_UI);
					exploreDungeon();
				}
			);
		RPG_UI.battle.init();
	}
	
	static public void fightMimiBoss() {
		RPG_UI.battle = new Battle(RPG_UI.player, area.miniBoss, area, true	,
				() -> {
					RPG_UI.changeUi(uiName.DUNGEON_UI);
					exploreDungeon();
				}
			);
		RPG_UI.battle.init();
	}
	
	static public void returnToLocation() {
		RPG_UI.dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
				new Speak[][] { { new Speak(Face.DEFAULT, "You went back to " + LocationManager.location.get(RPG_UI.currentLocation).getName()), new Speak(Face.DEFAULT, " ") } }, 
				() -> {
					RPG_UI.changeLocation(RPG_UI.currentLocation);
					RPG_UI.inDungeon = false;
				});
		RPG_UI.dialogue.init();
	}
}
