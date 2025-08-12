import java.util.HashMap;

public class ItemManager {
	static HashMap<Item.Id, Item> item = new HashMap<>();
	static {
		item.put(Item.Id.SMALL_HEALTH_POTION, new Potion(
				Item.Id.SMALL_HEALTH_POTION,
				"Small Health Potion",
				Potion.PotionType.HEALTH,
				20,
				""
			));
		item.put(Item.Id.MEDIUM_HEALTH_POTION, new Potion(
				Item.Id.MEDIUM_HEALTH_POTION,
				"Medium Health Potion",
				Potion.PotionType.HEALTH,
				75,
				""
			));
		item.put(Item.Id.BIG_HEALTH_POTION, new Potion(
				Item.Id.BIG_HEALTH_POTION,
				"Big Health Potion",
				Potion.PotionType.HEALTH,
				100,
				""
			));
		item.put(Item.Id.SMALL_MANA_POTION, new Potion(
				Item.Id.SMALL_MANA_POTION,
				"Small Mana Potion",
				Potion.PotionType.MANA,
				10,
				""
			));
		item.put(Item.Id.MEDIUM_MANA_POTION, new Potion(
				Item.Id.MEDIUM_MANA_POTION,
				"Medium Mana Potion",
				Potion.PotionType.MANA,
				50,
				""
			));
		item.put(Item.Id.BIG_MANA_POTION, new Potion(
				Item.Id.BIG_MANA_POTION,
				"Big Mana Potion",
				Potion.PotionType.MANA,
				75,
				""
			));
	}
	
	static {
		item.put(Item.Id.AIR_ORB, new ElementalOrb(
				Item.Id.AIR_ORB,
				"Air Orb",
				Element.AIR,
				""
			));
		item.put(Item.Id.GRASS_ORB, new ElementalOrb(
				Item.Id.GRASS_ORB,
				"Grass Orb",
				Element.GRASS,
				""
			));
		item.put(Item.Id.FIRE_ORB, new ElementalOrb(
				Item.Id.FIRE_ORB,
				"Fire Orb",
				Element.FIRE,
				""
			));
		item.put(Item.Id.WATER_ORB, new ElementalOrb(
				Item.Id.WATER_ORB,
				"Water Orb",
				Element.WATER,
				""
			));
	}
	
	static {
		item.put(
				Item.Id.FISTS, 
				new Weapon(Item.Id.FISTS, "Bare Fists", null, 2,
						new Attack("Jab", 1, Attack.Speed.NORMAL, 0, true), 
						new Attack("Hook", 1, Attack.Speed.NORMAL, 0, true), 
						5, null ));
		
		item.put(
				Item.Id.RUSTY_SWD, 
				new Weapon(Item.Id.RUSTY_SWD, "Rusty Sword", Weapon.WeaponClass.SWORDSMAN, 5,
						new Attack("Swing", 5, Attack.Speed.NORMAL, 0, true), 
						new Attack("Slash", 7, Attack.Speed.SLOW, 0, true), 
						5, "resource/images/ITEMS/WEAPONS/rustySword.png" ));

		item.put(
				Item.Id.IRON_SHORTSWD, 
				new Weapon(Item.Id.IRON_SHORTSWD, "Iron Shortsword", Weapon.WeaponClass.SWORDSMAN, 7,
						new Attack("Poke", 8, Attack.Speed.FAST, 0, true), 
						new Attack("Slice", 11, Attack.Speed.NORMAL, 0, true), 
						15, "resource/images/ITEMS/WEAPONS/ironShortsword.png" ));

		item.put(
				Item.Id.KNGT_GREATSWD, 
				new Weapon(Item.Id.KNGT_GREATSWD, "Knight's Greatsword", Weapon.WeaponClass.SWORDSMAN, 15,
						new Attack("Skull Splitter", 13, Attack.Speed.SLOW, 0, true), 
						new Attack("Swing Flick", 9, Attack.Speed.NORMAL, 0, true), 
						9, "resource/images/ITEMS/WEAPONS/knightGreatsword.png" ));

		item.put(
				Item.Id.RONIN_KATANA, 
				new Weapon(Item.Id.RONIN_KATANA, "Ronin's Katana", Weapon.WeaponClass.SWORDSMAN, 10,
						new Attack("Quick Draw", 9, Attack.Speed.FAST, 0, true), 
						new Attack("Precise Slash", 11, Attack.Speed.NORMAL, 0, true), 
						17, "resource/images/ITEMS/WEAPONS/roninKatana.png" ));

		item.put(
				Item.Id.ASSASSIN_DAGGER, 
				new Weapon(Item.Id.ASSASSIN_DAGGER, "Assassin's Daggers", Weapon.WeaponClass.SWORDSMAN, 8,
						new Attack("Quick Attack", 9, Attack.Speed.FAST, 0, true), 
						new Attack("Cross Cut", 10, Attack.Speed.FAST, 0, true), 
						20, "resource/images/ITEMS/WEAPONS/assassinDagger.png" ));

		//SPEARS
		item.put(
				Item.Id.WOOD_SPR, 
				new Weapon(Item.Id.WOOD_SPR, "Wooden Spear", Weapon.WeaponClass.LANCER, 4,
						new Attack("Pierce", 5, Attack.Speed.FAST, 0, true), 
						new Attack("Overhead Strike", 9, Attack.Speed.NORMAL, 0, true), 
						6, "resource/images/ITEMS/WEAPONS/woodSpear.png" ));

		item.put(
				Item.Id.HUNTER_SPR, 
				new Weapon(Item.Id.HUNTER_SPR, "Hunter's Spear", Weapon.WeaponClass.LANCER, 8,
						new Attack("Pierce", 5, Attack.Speed.FAST, 0, true), 
						new Attack("Overhead Strike", 9, Attack.Speed.NORMAL, 0, true), 
						9, "resource/images/ITEMS/WEAPONS/hunterSpear.png" ));

		item.put(
				Item.Id.IRON_WARSPR, 
				new Weapon(Item.Id.IRON_WARSPR, "Iron Warspear", Weapon.WeaponClass.LANCER, 12,
						new Attack("Power Strike", 8, Attack.Speed.NORMAL, 0, true), 
						new Attack("Upwards Strike", 10, Attack.Speed.NORMAL, 0, true), 
						7, "resource/images/ITEMS/WEAPONS/ironSpear.png" ));

		item.put(
				Item.Id.TOTS, 
				new Weapon(Item.Id.TOTS, "Trident of The Sea", Weapon.WeaponClass.LANCER, 20,
						new Attack("Waterfall", 10, Attack.Speed.SLOW, 10, false), 
						new Attack("Water Beam", 6, Attack.Speed.FAST, 5, false), 
						7, "resource/images/ITEMS/WEAPONS/guraTrident.png" ));

		item.put(
				Item.Id.KNGT_LANCE, 
				new Weapon(Item.Id.KNGT_LANCE, "Knight's Lance", Weapon.WeaponClass.LANCER, 15,
						new Attack("Power Strike", 8, Attack.Speed.NORMAL, 0, true), 
						new Attack("Charged Strike", 10, Attack.Speed.SLOW, 0, true), 
						6, "resource/images/ITEMS/WEAPONS/knightLance.png" ));

		//BOWS
		item.put(
				Item.Id.WOOD_BOW, 
				new Weapon(Item.Id.WOOD_BOW, "Wooden Bow", Weapon.WeaponClass.ARCHER, 3,
						new Attack("Shot", 5, Attack.Speed.NORMAL, 0, true), 
						new Attack("Charged Shot", 7, Attack.Speed.SLOW, 0, true), 
						7, "resource/images/ITEMS/WEAPONS/woodBow.png" ));

		item.put(
				Item.Id.ARCHER_BOW, 
				new Weapon(Item.Id.ARCHER_BOW, "Archer's Bow", Weapon.WeaponClass.ARCHER, 10,
						new Attack("Quick Shot", 4, Attack.Speed.FAST, 0, true), 
						new Attack("Piercing Shot", 10, Attack.Speed.SLOW, 0, true), 
						8, "resource/images/ITEMS/WEAPONS/archerBow.png" ));

		item.put(
				Item.Id.SWIFT_BOW, 
				new Weapon(Item.Id.SWIFT_BOW, "Swift Bow", Weapon.WeaponClass.ARCHER, 6,
						new Attack("Quick Shot", 5, Attack.Speed.FAST, 0, true), 
						new Attack("Rapid Fire", 15, Attack.Speed.FAST, 0, true), 
						15, "resource/images/ITEMS/WEAPONS/swiftBow.png" ));

		item.put(
				Item.Id.BOTC, 
				new Weapon(Item.Id.BOTC, "Bow of The Cosmos", Weapon.WeaponClass.ARCHER, 15,
						new Attack("Meteor Shower", 10, Attack.Speed.NORMAL, 7, true), 
						new Attack("Shooting Star", 15, Attack.Speed.SLOW, 15, true), 
						13, "resource/images/ITEMS/WEAPONS/cosmicBow.png" ));

		//STAVES
		item.put(
				Item.Id.STICK, 
				new Weapon(Item.Id.STICK, "Stick", Weapon.WeaponClass.MAGE, 3,
						new Attack("Magic Missile", 4, Attack.Speed.FAST, 2, true), 
						new Attack("Arcan Spark", 5, Attack.Speed.NORMAL, 4, true), 
						8, "resource/images/ITEMS/WEAPONS/stick.png" ));

		item.put(
				Item.Id.APP_STF, 
				new Weapon(Item.Id.APP_STF, "Apprentice's Staff", Weapon.WeaponClass.MAGE, 7,
						new Attack("Zoltraak Rapid", 5, Attack.Speed.FAST, 7, false), 
						new Attack("Zoltraak", 10, Attack.Speed.NORMAL, 10, false), 
						15, "resource/images/ITEMS/WEAPONS/fernStaff.png" ));

		item.put(
				Item.Id.WIZARD_STF, 
				new Weapon(Item.Id.WIZARD_STF, "Grand Wizard's Staff", Weapon.WeaponClass.MAGE, 10,
						new Attack("Arcan Beam", 6, Attack.Speed.FAST, 8, true), 
						new Attack("Arcan Blast", 15, Attack.Speed.SLOW, 13, true), 
						13, "resource/images/ITEMS/WEAPONS/wizardStaff.png" ));

		item.put(
				Item.Id.ELVEN_STF, 
				new Weapon(Item.Id.ELVEN_STF, "Elven Staff", Weapon.WeaponClass.MAGE, 15,
						new Attack("Judradjim", 10, Attack.Speed.FAST, 13, false), 
						new Attack("Vollzanbel", 15, Attack.Speed.SLOW, 20, false), 
						13, "resource/images/ITEMS/WEAPONS/frierenStaff.png" ));

		//BOOKS
		item.put(
				Item.Id.STUDENT_BK, 
				new Weapon(Item.Id.STUDENT_BK, "Student's Notebook", Weapon.WeaponClass.MAGE, 5,
						new Attack("Physics", 5, Attack.Speed.FAST, 5, true), 
						new Attack("Calculus", 8, Attack.Speed.NORMAL, 10, true), 
						7, "resource/images/ITEMS/WEAPONS/studentBook.png" ));

		item.put(
				Item.Id.SORCERY_BK, 
				new Weapon(Item.Id.SORCERY_BK, "Book of Sorcery", Weapon.WeaponClass.MAGE, 7,
						new Attack("Basic Spells", 5, Attack.Speed.NORMAL, 7, true), 
						new Attack("Casting Spells 101", 9, Attack.Speed.NORMAL, 10, true), 
						8, "resource/images/ITEMS/WEAPONS/sorceryBook.png" ));

		item.put(
				Item.Id.KOTAO, 
				new Weapon(Item.Id.KOTAO, "Knowledge of The Ancient Ones", Weapon.WeaponClass.MAGE, 10,
						new Attack("Tentacle Strike", 8, Attack.Speed.NORMAL, 13, false), 
						new Attack("WAH", 10, Attack.Speed.FAST, 15, false), 
						10, "resource/images/ITEMS/WEAPONS/inaBook.png" ));

		item.put(
				Item.Id.ELF_GRIMOIRE, 
				new Weapon(Item.Id.ELF_GRIMOIRE, "Grimoire of The Last Elf", Weapon.WeaponClass.MAGE, 15,
						new Attack("Ancient Power", 13, Attack.Speed.NORMAL, 20, false), 
						new Attack("The Height of Magic", 25, Attack.Speed.FAST, 30, false), 
						13, "resource/images/ITEMS/WEAPONS/grimoire.png" ));
	}
	
	static public void changeAttack(Weapon weapon){
		switch(weapon.element){
		case FIRE:
			switch(weapon.id){
			//SWORDS
			case RUSTY_SWD:
				weapon.attacks[0].changeNameMana("Scorched Cleave", 2);
				weapon.attacks[1].changeNameMana("Inferno Thrust", 2);
				break;

			case IRON_SHORTSWD:
				break;

			case KNGT_GREATSWD:
				break;

			case RONIN_KATANA:
				break;

			case ASSASSIN_DAGGER:
				break;

				//SPEARS
			case WOOD_SPR:
				weapon.attacks[0].changeNameMana("Blazing Spear", 2);
				weapon.attacks[1].changeNameMana("Fire Lance", 2);
				break;

			case HUNTER_SPR:
				break;

			case IRON_WARSPR:
				break;

			case KNGT_LANCE:
				break;

				//BOWS
			case WOOD_BOW:
				break;

			case ARCHER_BOW:
				break;

			case SWIFT_BOW:
				break;

			case BOTC:
				break;

				//STAVES
			case STICK:
				break;

			case WIZARD_STF:
				break;

				//BOOKS
			case STUDENT_BK:
				weapon.attacks[0].changeNameMana("Thermodynamics", 2);
				weapon.attacks[1].changeNameMana("Infrared Light", 4);
				break;

			case SORCERY_BK:
				break;
			}
			break;

		case WATER:
			switch(weapon.id){
			//SWORDS
			case RUSTY_SWD:
				weapon.attacks[0].changeNameMana("Sea Slash", 2);
				weapon.attacks[1].changeNameMana("Tidal Wave", 2);
				break;

			case IRON_SHORTSWD:
				break;

			case KNGT_GREATSWD:
				break;

			case RONIN_KATANA:
				break;

			case ASSASSIN_DAGGER:
				break;

				//SPEARS
			case WOOD_SPR:
				weapon.attacks[0].changeNameMana("Hydro Pierce", 2);
				weapon.attacks[1].changeNameMana("Wave Strike ", 2);
				break;

			case HUNTER_SPR:
				break;

			case IRON_WARSPR:
				break;

			case KNGT_LANCE:
				break;

				//BOWS
			case WOOD_BOW:
				break;

			case ARCHER_BOW:
				break;

			case SWIFT_BOW:
				break;

			case BOTC:
				break;

				//STAVES
			case STICK:
				break;

			case WIZARD_STF:
				break;

				//BOOKS
			case STUDENT_BK:
				weapon.attacks[0].changeNameMana("Hydrodynamics", 2);
				weapon.attacks[1].changeNameMana("Refraction", 4);
				break;

			case SORCERY_BK:
				break;
			}
			break;

		case GRASS:
			switch(weapon.id){
			//SWORDS
			case RUSTY_SWD:
				weapon.attacks[0].changeNameMana("Vine Thorns", 2);
				weapon.attacks[1].changeNameMana("Whip of Thorns", 2);
				break;

			case IRON_SHORTSWD:
				break;

			case KNGT_GREATSWD:
				break;

			case RONIN_KATANA:
				break;

			case ASSASSIN_DAGGER:
				break;

				//SPEARS
			case WOOD_SPR:
				weapon.attacks[0].changeNameMana("Thorns of Grass", 2);
				weapon.attacks[1].changeNameMana("Vine Strike ", 2);
				break;

			case HUNTER_SPR:
				break;

			case IRON_WARSPR:
				break;

			case KNGT_LANCE:
				break;

				//BOWS
			case WOOD_BOW:
				break;

			case ARCHER_BOW:
				break;

			case SWIFT_BOW:
				break;

			case BOTC:
				break;

				//STAVES
			case STICK:
				break;

			case WIZARD_STF:
				break;

				//BOOKS
			case STUDENT_BK:
				weapon.attacks[0].changeNameMana("Geodynamics", 2);
				weapon.attacks[1].changeNameMana("UV-Rays", 4);
				break;

			case SORCERY_BK:
				break;
			}
			break;

		case AIR:
			switch(weapon.id){
			//SWORDS
			case RUSTY_SWD:
				weapon.attacks[0].changeNameMana("Cyclone Blade", 2);
				weapon.attacks[1].changeNameMana("Whirlwind Strike", 2);
				break;

			case IRON_SHORTSWD:
				break;

			case KNGT_GREATSWD:
				break;

			case RONIN_KATANA:
				break;

			case ASSASSIN_DAGGER:
				break;

				//SPEARS
			case WOOD_SPR:
				weapon.attacks[0].changeNameMana("Windpiercer", 2);
				weapon.attacks[1].changeNameMana("Cyclone  Strike", 2);
				break;

			case HUNTER_SPR:
				break;

			case IRON_WARSPR:
				break;

			case KNGT_LANCE:
				break;

				//BOWS
			case WOOD_BOW:
				break;

			case ARCHER_BOW:
				break;

			case SWIFT_BOW:
				break;

			case BOTC:
				break;

				//STAVES
			case STICK:
				break;

			case WIZARD_STF:
				break;

				//BOOKS
			case STUDENT_BK:
				weapon.attacks[0].changeNameMana("Aerodynamics", 2);
				weapon.attacks[1].changeNameMana("Rayleigh Scattering", 4);
				break;

			case SORCERY_BK:
				break;

			}
			break;
		}
	}
}
