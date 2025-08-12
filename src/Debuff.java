public class Debuff{
	public enum Type{
		NONE,
		POISON,
		BURN,
		SLIMED
	}
	String name;
	int duration;
	int damage, debuffAmount;
	Type type;
	Character character;
	boolean isApplied;
	String applyMessage;
	String tickMessage;
	
	public Debuff (String name, int damage, Type type){
		this.name = name;
		this.duration = 0;
		this.damage = damage;
		this.type = type;
	}
	public void apply(Character character, int duration){
		if(character.debuff.type != Debuff.Type.NONE) {
			this.duration = duration;
			this.character = character;
			applyMessage = null;
			switch(type){
			case Debuff.Type.POISON:
				applyMessage = "POISONED";
				break;
			case Debuff.Type.BURN:
				applyMessage = "BURNT";
				break;
			case Debuff.Type.SLIMED:
				applyMessage = "SLIMED";
				character.speed -= debuffAmount;
				break;
			}
			
			isApplied = true;
		}
	}
	
	public void tick() {
		this.duration--;
		if (duration <= 0) {
			tickMessage = null;
			switch(type){
			case Debuff.Type.POISON:
				tickMessage = " recovered from POISON";
				break;
			case Debuff.Type.BURN:
				tickMessage = " extinguished the flames from BURN";
				break;
			case Debuff.Type.SLIMED:
				tickMessage = " is no longer covered in SLIME";
				character.speed += this.debuffAmount;
				break;
			}
		}else {
			character.health -= damage;
			character.displayStats();
			//check if character is dead
			//check what class is it
			//if player, player loses some items
			//if enemy, player get rewards
			
			tickMessage = null;
			switch(type){
			case Debuff.Type.POISON:
				tickMessage = "took damage from POISON";
				break;
			case Debuff.Type.BURN:
				tickMessage = "took damage from BURN";
				break;
			case Debuff.Type.SLIMED:
				tickMessage = "is covered in SLIME";
				break;
			}
		}
	}
}
