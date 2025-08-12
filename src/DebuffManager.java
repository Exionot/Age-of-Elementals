import java.util.HashMap;
public class DebuffManager {
	static HashMap<Debuff.Type, Debuff> debuffs = new HashMap<>();
	
	static {
		debuffs.put(Debuff.Type.NONE, new Debuff("", 0, Debuff.Type.NONE));
		debuffs.put(Debuff.Type.BURN, new Debuff("Burn", 10, Debuff.Type.BURN));
		debuffs.put(Debuff.Type.POISON, new Debuff("Poison", 15, Debuff.Type.POISON));
		debuffs.put(Debuff.Type.SLIMED, new Debuff("Slimed", 0, Debuff.Type.SLIMED));
	}
}
