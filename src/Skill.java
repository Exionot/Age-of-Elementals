public class Skill {
	public enum ID{
		BASE_SKILL,
		SHARPNESS,
		POWER_LIMBS,
		EXTRA_SHARP,
		FWB
	}

	public enum BuffType{
		NONE,
		ATTACK,
		DEFENSE,
		SPEED
	}
	String name, overview;
	BuffType[] buff;
	int cost;
	int[] buffAmount;
	Skill[] prerequisite;
	boolean isUnlocked;
	String imagePath;

	public Skill(ID id, String name, String overview, int cost, Skill.BuffType[] type, int[] buffAmount, String imagePath, Skill... toUnlock){
		this.name = name;
		this.overview = overview;
		this.cost = cost;
		this.buff = type;
		this.buffAmount = buffAmount;
		this.prerequisite = toUnlock;
		this.imagePath = imagePath;
		this.isUnlocked = false;
	}

	public void applySkill(Character player){
		for(int i = 0; i < buff.length; i++) {
			switch(this.buff[i]){
			case NONE:
				break;

			case ATTACK:
				player.damage += this.buffAmount[i];
				break;

			case DEFENSE:
				player.defense += this.buffAmount[i];
				break;

			case SPEED:
				player.speed += this.buffAmount[i];
				break;
			}
		}
		isUnlocked = true;
	}
}