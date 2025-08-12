import java.util.HashMap;

public class EnemyManager {
	static HashMap<EnemyID, Enemy> enemy = new HashMap<>();
	
	static {
		//String name, int health, int attack, int defense, int speed, int gold ,int xp, String image
		
		enemy.put(EnemyID.GOBLIN, new Enemy("Goblin", 20, 7, 10, 15, 3, 10, Debuff.Type.NONE, null));
		enemy.put(EnemyID.TREASURE_GOBLIN, new Enemy("Treasure Goblin", 15, 3, 5, 25, 10, 5,  Debuff.Type.POISON, null));
		enemy.put(EnemyID.WOLF, new Enemy("Wolf", 25, 7, 10, 15, 5, 20,  Debuff.Type.NONE, null));
		enemy.put(EnemyID.BAUSERST_GUARD, new Enemy("Bauserst Guard", 999, 999, 999, 999, 0, 0,  Debuff.Type.NONE, "resource/images/RPG Icons/kolheGuardCrop.png"));
		enemy.put(EnemyID.CHEST_MIMIC, new Enemy("Chest Mimic", 45, 5, 15, 5, 50, 30,  Debuff.Type.NONE, null));
	}
}
