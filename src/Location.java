import java.util.ArrayList;

public class Location {
	public enum Id{
		UNKNOWN,
		WAGLI_FOREST,
		OM_CABIN,
		TREE_OF_VITALITY,
		WAGLI,
		LANDER,
		KLEE_TRIBE,
		GOBLIN_OUTPOST,
		BAUSERST
	}
	private String name;
	private Npc[] npc;
	private Location.Id[] exitLoc;
	private SubLocation.Id[] subLoc;
	private Shop.Id[] shop;
	private String imagePath;
	private String musicPath;
	private Quest.Id[] prerequisite;
	private Area area;
	private boolean isUnlocked;
	
	public Location(String name, Npc[] npc, Location.Id[] exitLoc ,SubLocation.Id[] subLoc, Shop.Id[] shop, Area area, String imagePath, String musicPath){
		this.name = name;
		this.npc = npc;
		this.exitLoc = exitLoc;
		this.subLoc = subLoc;
		this.shop = shop;
		this.area = area;
		this.imagePath = imagePath;
		this.musicPath = musicPath;
	}
	
	public boolean isUnlocked() {
		ArrayList<Quest> quests = new ArrayList<>();
		for (Quest.Id req : prerequisite) {
			Quest quest = QuestManager.quest.get(req);
			quests.add(quest);
		}
		for (Quest q : quests) {
			if (!q.isCompleted) {
				return false;
			}
		}
		return true;
	}
	
	public String getName() {
		return name;
	}
	
	public Npc[] getNpc() {
		return npc;
	}
	
	public Location.Id[] getExitLocation() {
		return exitLoc;
	}
	
	public SubLocation.Id[] getSubLocation() {
		return subLoc;
	}
	
	public Shop.Id[] getShop() {
		return shop;
	}
	
	public Area getArea() {
		return area;
	}
	
	public String getImg() {
		return imagePath;
	}
	
	public String getMusic() {
		return musicPath;
	}
	
}


class SubLocation extends Location{
	public enum Id{
		ALCHEMIST_HOUSE,
		FARMER_HOUSE,
		LANDER_WOODS
		
		
	}
	public SubLocation(String name, Npc[] npc, String imagePath, String musicPath){
		super(name, npc, new Location.Id[] {}, new SubLocation.Id[] {}, new Shop.Id[] {}, null, imagePath, musicPath);
	}
}

class Shop extends Location{
	public enum Id{
		DRUID_SHOP,
		ALCHEMIST_SHOP
	}
	ArrayList<Item> shopItems = new ArrayList<>();
	ArrayList<Integer> shopPrices = new ArrayList<>();
	public Shop(String name, Item[] items, int[] prices, String image, String musicPath) {
		super(name, new Npc[] {}, new Location.Id[] {}, new SubLocation.Id[] {}, new Shop.Id[] {}, null, image, musicPath);
		try {
			for(Item item: items) {
				shopItems.add(item);
			}
			for(int i : prices) {
				shopPrices.add(i);
			}
		} catch (NullPointerException e) {}
	}
	
}
