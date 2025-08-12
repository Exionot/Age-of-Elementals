public class Attack {
	String name;
	int damage, manaCost;
	Speed speed;
	boolean hasMagicAffinity;

	public Attack(String name, int damage, Speed speed, int manaCost, boolean canFuse){
		this.name = name;
		this.damage = damage;
		this.speed = speed;
		this.manaCost = manaCost;
		this.hasMagicAffinity = canFuse;
	}

	public enum Speed{
		FAST,
		NORMAL,
		SLOW
	}

	public void changeNameMana(String name, int mana){
		this.name = name;
		this.manaCost += mana;
	}

	public void use(Character enemy){
		RPG_UI.player.mana -= this.manaCost;
		enemy.health -= this.damage + RPG_UI.player.weapon.getDamage();
		enemy.displayStats();
				//System.out.println("Attacked using " + this.name);

	}
}