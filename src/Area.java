
public class Area {
	enum ID{
		WAGLI_FOREST,
		FOREST,
		CAVERN,
		RIVERSIDE,
		FIELDS,
		SHORE
	}
	Element element;
	int buffAmount;
	Enemy[] enemies;
	Enemy miniBoss;
	String imagePath, musicPath;
	
	public Area(Element element, int buff, Enemy[] enemies, Enemy miniBoss, String imagePath, String musicPath) {
		this.element = element;
		this.buffAmount = buff;
		this.enemies = enemies;
		this.miniBoss = miniBoss;
		this.imagePath = imagePath;
		this.musicPath = musicPath;
	}
}
