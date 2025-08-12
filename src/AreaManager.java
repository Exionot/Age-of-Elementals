import java.util.HashMap;

public class AreaManager {
	static HashMap<Area.ID, Area> area = new HashMap<>();
	
	static {
		area.put(Area.ID.FOREST, 
				new Area(
						Element.GRASS,
						5,
						new Enemy[] {
								EnemyManager.enemy.get(EnemyID.WOLF),
								EnemyManager.enemy.get(EnemyID.GOBLIN)
						},
						EnemyManager.enemy.get(EnemyID.WOLF),
						"",
						""
						)
			);
	}
}
