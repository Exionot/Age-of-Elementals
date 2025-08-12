import java.util.HashMap;


public class QuestManager {
	static HashMap<Quest.Id, Quest> quest = new HashMap<>();
	static {
		quest.put(Quest.Id.TEST, new Quest(Quest.Id.TEST, "quest test", "this is a quest"));
		quest.put(Quest.Id.GO_TO_VILLAGE, new Quest(Quest.Id.GO_TO_VILLAGE, "Enter The Village", "You are now on your own, travel back the path and enter the Wagli Village"));
	}
	
	static public void questCheck() {
		for (Quest quest : RPG_UI.player.activeQuest) {
			switch (quest.id) {
			case TEST:
				break;
				
			case GO_TO_VILLAGE:
				if (RPG_UI.currentLocation == Location.Id.WAGLI) {
					RPG_UI.dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK) },
							new Speak[][] { { new Speak(Face.DEFAULT, "You finally reached the village."), new Speak(Face.DEFAULT, "The architechture look old, as if it were the medieval ages."), new Speak(Face.DEFAULT, "Better get started with the alchemist's house"), new Speak(Face.DEFAULT, " ") } }, 
							() -> {
								RPG_UI.player.addQuest(Quest.Id.MEET_ALCHEMIST, false);
								for (Quest q : RPG_UI.player.activeQuest) {
									if (q.id == Quest.Id.GO_TO_VILLAGE) {
										q.endQuest();
									}
								}
							});
					RPG_UI.dialogue.init();
				}
				break;
				
			case MEET_ALCHEMIST:
				if (RPG_UI.currentSubLocation == SubLocation.Id.ALCHEMIST_HOUSE) {
					RPG_UI.dialogue = new Dialogue(new Npc[] { NpcManager.npc.get(NpcID.BLANK), NpcManager.npc.get(NpcID.ALCHEMIST) },
							new Speak[][] { 
						{ new Speak(Face.DEFAULT, "You entered the alchemist's house.."), new Speak(Face.DEFAULT, "You see no one but potions and books lying around."), new Speak(Face.DEFAULT, "I guess nobody's home.."), new Speak(Face.DEFAULT, " ") },
						{ new Speak(Face.DEFAULT, "HEY!"), new Speak(Face.DEFAULT, "Are you new here?"), new Speak(Face.DEFAULT, "I guess nobody's home.."), new Speak(Face.DEFAULT, " ")}
						}, 
							() -> {
								RPG_UI.player.addQuest(Quest.Id.MEET_ALCHEMIST, false);
								for (Quest q : RPG_UI.player.activeQuest) {
									if (q.id == Quest.Id.GO_TO_VILLAGE) {
										q.endQuest();
									}
								}
							});
					RPG_UI.dialogue.init();
				}
				break;
			}
		}
	}
}
