import java.util.HashMap;

public class LocationManager {
	static HashMap<SubLocation.Id, SubLocation> subLocation = new HashMap<>();
	static HashMap<Location.Id, Location> location = new HashMap<>();
	static HashMap<Shop.Id, Shop> shop = new HashMap<>();
	
	static {
		location.put(
				Location.Id.UNKNOWN, 
				new Location(
						"???", 
						new Npc[] {},
						new Location.Id[] {}, 
						new SubLocation.Id[] {}, 
						new Shop.Id[] {}, 
						null,
						"resource/images/WagliForest.png",
						""
						)
				);
		location.put(
				Location.Id.WAGLI_FOREST, 
				new Location(
						"Wagli Forest", 
						new Npc[] {
								NpcManager.npc.get(NpcID.MINT_EVERGREEN),
								
						},
						new Location.Id[] {
								Location.Id.WAGLI,
								Location.Id.OM_CABIN,
								Location.Id.TREE_OF_VITALITY, 
						}, 
						new SubLocation.Id[] {}, 
						new Shop.Id[] {
								
						}, 
						AreaManager.area.get(Area.ID.FOREST),
						"resource/images/LOCATION/WAGLI_FOREST_01.png",
						""
						)
				);
		location.put(
				Location.Id.OM_CABIN, 
				new Location(
						"Ominous Man's Cabin",
						new Npc[] {
								NpcManager.npc.get(NpcID.OMINOUS_MAN),
						},
						new Location.Id[] {
								Location.Id.WAGLI_FOREST,
								Location.Id.TREE_OF_VITALITY, 
						},
						new SubLocation.Id[] {}, 
						new Shop.Id[] {},
						AreaManager.area.get(Area.ID.FOREST),
						"resource/images/LOCATION/OMINOUS_MAN_HOUSE_01.png",
						""
						)
				);
		location.put(
				Location.Id.WAGLI, 
				new Location(
						"Wagli Village", 
						new Npc[] {},
						new Location.Id[] {
								Location.Id.WAGLI_FOREST,
						}, 
						new SubLocation.Id[] {
								SubLocation.Id.ALCHEMIST_HOUSE
						}, 
						new Shop.Id[] {
								Shop.Id.ALCHEMIST_SHOP
						}, 
						AreaManager.area.get(Area.ID.FOREST),
						"resource/images/LOCATION/WAGLI_VILLAGE_01.png",
						""
						)
				);
		location.put(
				Location.Id.TREE_OF_VITALITY, 
				new Location(
						"Tree of Vitality", 
						new Npc[] {},
						new Location.Id[] {
								Location.Id.WAGLI,
								Location.Id.WAGLI_FOREST,
								Location.Id.OM_CABIN
						}, 
						new SubLocation.Id[] {}, 
						new Shop.Id[] {}, 
						AreaManager.area.get(Area.ID.FOREST),
						"resource/images/LOCATION/TREE_OF_VITALITY_01.png",
						""
						)
				);
	}
	
	static {
		subLocation.put(SubLocation.Id.ALCHEMIST_HOUSE, new SubLocation(
				"Alchemist's House",
				new Npc[] {
						NpcManager.npc.get(NpcID.MINT_EVERGREEN),
				},
				"",
				""
			));
	}
	
	static {
		shop.put(Shop.Id.ALCHEMIST_SHOP, new Shop(
				"Achemist's Shop",
				new Item[] {
						ItemManager.item.get(Item.Id.SMALL_HEALTH_POTION),
						ItemManager.item.get(Item.Id.IRON_SHORTSWD),
						ItemManager.item.get(Item.Id.APP_STF),
						ItemManager.item.get(Item.Id.BIG_HEALTH_POTION),
						ItemManager.item.get(Item.Id.BOTC),
						ItemManager.item.get(Item.Id.TOTS),
						ItemManager.item.get(Item.Id.SWIFT_BOW),
						ItemManager.item.get(Item.Id.BIG_MANA_POTION),
				},
				new int[] {
						10,
						25,
						30,
						45,
						70,
						60,
						55,
						45
				}, 
				"",
				""
				));
	}
	
}
