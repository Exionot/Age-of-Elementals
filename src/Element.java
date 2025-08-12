public enum Element {
	NONE(0, 0),
	FIRE(8, 2),
	WATER(6, 5),
	GRASS(4, 8),
	AIR(3, 10);

	private final int attackBuff, speedBuff;

	private Element(int attackBuff, int speedBuff){
		this.attackBuff = attackBuff;
		this.speedBuff = speedBuff;
	}

	public int getAtkBuff(){
		return attackBuff;
	}

	public int getSpeedBuff(){
		return speedBuff;
	}
}