import java.util.HashMap;

public class NpcManager {
	static HashMap<NpcID, Npc> npc = new HashMap<>();
	
	// DEFAULT, HAPPY, SAD, ANGRY, FEAR, SMUG, SMILE
	static {
		npc.put(NpcID.BLANK, 
				new Npc("", 
						new String[] {
								""
								},
						new Speak[][] {
								
								}
						)
				);
		npc.put(NpcID.OMINOUS_MAN, 
				new Npc("Ominous Man", 
						new String[] {
								"resource/images/NPC/OMINOUS_MAN_DEFAULT.png"
								},
						new Speak[][] {
								
								}
						)
				);
		npc.put(NpcID.NEXXRIN, 
				new Npc("Nexxrin", 
						new String[] {
								"resource/images/NPC/OMINOUS_MAN_DEFAULT.png"
								},
						new Speak[][] {
								new Speak[] {
										new Speak (Face.DEFAULT, " ")
								},
								new Speak[] {
										new Speak (Face.SMILE, "Falling from a random portal in the sky is not normal you know?"), new Speak (Face.DEFAULT, " ")
								},
								}
						)
				);
		npc.put(NpcID.BAUSERST_GUARD, 
				new Npc("Bauserst Guard", 
						new String[] {
								"resource/images/RPG Icons/kolheGuardCrop.png"
								},
						new Speak[][] {
								
								}
						)
				);
		npc.put(NpcID.MINT_EVERGREEN,
				new Npc("Mint", 
						new String[] {
								"resource/images/NPC/MINT_EVERGREEN_DEFAULT.png", 
								"resource/images/NPC/MINT_EVERGREEN_HAPPY.png", 
								"", 
								"",
								"", 
								"", 
								"resource/images/NPC/MINT_EVERGREEN_SMILE.png"
								},
						new Speak[][] {
								new Speak[] {
										new Speak (Face.DEFAULT, " ")
								},
								new Speak[] {
										new Speak (Face.SMILE, "THIS IS A TEST!"), new Speak (Face.DEFAULT, " ")
								},
								new Speak[] {
										new Speak (Face.SMILE, "THIS IS A TEST!"), new Speak (Face.HAPPY, "This is actually a duplicate"), new Speak (Face.DEFAULT, " ")
								},
								new Speak[] {
										new Speak (Face.SMILE, "THIS IS NOT A TEST!"), new Speak (Face.HAPPY, "Just kidding!"), new Speak (Face.DEFAULT, " ")
								}
								}
						)
				);
		npc.put(NpcID.ALCHEMIST, 
				new Npc("Nexxrin", 
						new String[] {
								""
								},
						new Speak[][] {
								new Speak[] {
										new Speak (Face.DEFAULT, " ")
								},
								new Speak[] {
										new Speak (Face.SMILE, "Alchemist things"), new Speak (Face.DEFAULT, " ")
								},
								}
						)
				);
	}
}
