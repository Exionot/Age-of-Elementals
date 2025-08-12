
class Item {
	public enum Id{
		//POTIONS
		SMALL_HEALTH_POTION,
		MEDIUM_HEALTH_POTION,
		BIG_HEALTH_POTION,
		SMALL_MANA_POTION,
		MEDIUM_MANA_POTION,
		BIG_MANA_POTION,
		
		//ELEMENT ORBS
		AIR_ORB,
		GRASS_ORB,
		FIRE_ORB,
		WATER_ORB,
		
		//FIST
		FISTS,
		
		//SWORDS
		RUSTY_SWD,
		IRON_SHORTSWD,
		KNGT_GREATSWD,
		RONIN_KATANA,
		ASSASSIN_DAGGER,

		//SPEARS
		WOOD_SPR,
		HUNTER_SPR,
		IRON_WARSPR,
		TOTS,
		KNGT_LANCE,

		//BOWS
		WOOD_BOW,
		ARCHER_BOW,
		SWIFT_BOW,
		BOTC,

		//STAFFS
		STICK,
		APP_STF,
		WIZARD_STF,
		ELVEN_STF,

		//BOOKS
		STUDENT_BK,
		SORCERY_BK,
		KOTAO,
		ELF_GRIMOIRE
	}
	public enum Type{
		POTION,
		WEAPON,
		EQUIPMENT,
		ORB
	}
	
	String name;
	String imagePath;
	Item.Type type;
	int quantity;
	Item.Id id;
	boolean canBeDiscarded;
	
	public Item(Item.Id id, String name, String imagePath) {
		this.name = name;
		this.imagePath = imagePath;
		this.quantity = 0;
		this.id = id;
		this.canBeDiscarded = true;
	}
	
	public Item.Type getType(){
		return type;
	}
	
}

class Weapon extends Item {
	public enum WeaponClass{
		SWORDSMAN,
		LANCER,
		ARCHER,
		MAGE
	}
	
	int speed, damage;
	int bonusDamage = 0;
	Element element;
	WeaponClass weaponClass;
	Attack[] attacks;
	boolean hasFused = false;


	public Weapon(Item.Id id, String name, WeaponClass weaponClass, int damage, Attack attack1, Attack attack2, int speed, String path){
		super(id, name, path);
		this.damage = damage;
		this.speed = speed;
		this.attacks = new Attack[3];
		attacks[0] = attack1;
		attacks[1] = attack2;
		this.element = Element.NONE;
		this.type = Item.Type.WEAPON;
	}

	public void fuseElement(Element element){
		if(!hasFused){
			this.element = element;
			this.damage += element.getAtkBuff();
			this.speed += element.getSpeedBuff();
			this.hasFused = true;
			ItemManager.changeAttack(this);
		}
	}
	
	public int getDamage() {
		return this.damage + this.bonusDamage;
	}

	public void useAttack(int i){
		if(i >= 0 && i < attacks.length){
			attacks[i].use(RPG_UI.activeEnemy);
		}else {
			System.out.println("invalid index");
		}
	}
	
	 public void equipItem(int num) {
		 if (this.quantity == 1) {
			 for (int i = 0; i < RPG_UI.player.bag.size(); i++) {
				 if (RPG_UI.player.bag.get(i).type == Item.Type.WEAPON) {
					 Weapon weapon = (Weapon)RPG_UI.player.bag.get(i);
					 if (weapon == RPG_UI.player.weapon) { // duplicate is found
						 if (weapon == this) { // current weapon is a duplicate of preview item
							 System.out.println("current weapon is a duplicate of preview item");
							 if (weapon.element != RPG_UI.player.weapon.element) { // elements do not match, swap preview item and current weapon
								 System.out.println("elements do not match, swap preview item and current weapon");
								 RPG_UI.player.bag.set(num, this);
								 RPG_UI.player.weapon = this;
								 RPG_UI.changeUi(uiName.INVENTORY_UI);
								 RPG_UI.previewItem(num);
								 break;
							 } // elements match, play equip sound but do nothing
						 }else { // its not a duplicate of preview item, check if its elements match
							 if (weapon.element == RPG_UI.player.weapon.element) { // elements match, equip preview item and increment duplicate
								 System.out.println("elements match, equip preview item and increment duplicate");
								 System.out.println(weapon.name);
								 weapon.quantity++;
								 RPG_UI.player.weapon = this;
								 RPG_UI.player.bag.remove(num);
								 RPG_UI.changeUi(uiName.INVENTORY_UI);
								 RPG_UI.previewItem(i);
								 break;
							 }else { // elements do not match, equip preview item and add weapon to bag
								 System.out.println("elements do not match, equip preview item and add weapon to bag");
								 RPG_UI.player.bag.set(i, weapon);
								 RPG_UI.player.weapon = this;
								 RPG_UI.changeUi(uiName.INVENTORY_UI);
								 RPG_UI.previewItem(num);
								 break;
							 }
							 
						 }
					 }else { // duplicate is not found, check preview item quantity
						 if (i == (RPG_UI.player.bag.size() - 1)) {
							 System.out.println("duplicate is not found, check preview item quantity");
							 System.out.println(" quantity is 1, swap preview item and current weapon");
							 RPG_UI.player.bag.set(num, RPG_UI.player.weapon);
							 RPG_UI.player.weapon = this;
							 RPG_UI.changeUi(uiName.INVENTORY_UI);
							 RPG_UI.previewItem(num);
						 }
					 }
				 }
				 
			 }
		 }else {
			 if (this == RPG_UI.player.weapon && this.element == RPG_UI.player.weapon.element) {
				 
			 }else {
				 this.quantity--;
				 RPG_UI.player.bag.add(RPG_UI.player.weapon);
				 RPG_UI.player.weapon = this;
				 RPG_UI.changeUi(uiName.INVENTORY_UI);
				 RPG_UI.previewItem(num);
			 }
		 }
	 }
}

class Equipment extends Item{
	public Equipment(Item.Id id, String name, String path) {
		super(id, name, path);
		this.type = Item.Type.EQUIPMENT;
	}
}

class Potion extends Item{
	public enum PotionType{
		HEALTH,
		MANA
	}
	PotionType potType;
	int effectAmount;
	public Potion(Item.Id id, String name, PotionType type, int effectAmount, String imagePath) {
		super(id, name, imagePath);
		this.potType = type;
		this.effectAmount = effectAmount;
		this.type = Item.Type.POTION;
	}

	public void usePotion() {
		switch (potType){
			case PotionType.HEALTH:
				RPG_UI.player.health += effectAmount;
				RPG_UI.player.health = RPG_UI.player.health > RPG_UI.player.maxHealth ? RPG_UI.player.maxHealth : RPG_UI.player.health;
				break;
			case PotionType.MANA:
				RPG_UI.player.mana += effectAmount;
				RPG_UI.player.mana = RPG_UI.player.mana > RPG_UI.player.maxMana ? RPG_UI.player.maxMana : RPG_UI.player.mana;
				break;
		}
		if (this.quantity == 1) {
			RPG_UI.player.bag.remove(this);
		}else {
			this.quantity--;
		}
		AudioManager.audio.get(Audio.Id.POTION_DRINK).volSet(RPG_UI.uiVol);
		AudioManager.audio.get(Audio.Id.POTION_DRINK).play();
		RPG_UI.changeUi(uiName.INVENTORY_UI);
		RPG_UI.player.displayStats();
		System.out.println(RPG_UI.player.mana += effectAmount);
	}
}

class ElementalOrb extends Item {
	Element element;
	public ElementalOrb(Item.Id id, String name, Element element, String imagePath) {
		super(id, name, imagePath);
		this.element = element;
		this.type = Type.ORB;
		this.canBeDiscarded = false;
	}
	
	public void useOrb() {
		RPG_UI.player.weapon.fuseElement(element);
	}
}
