
public class Quest {
	public enum Id{
		TEST,
		GO_TO_VILLAGE,
		MEET_ALCHEMIST
	}
	String name;
	boolean isActive, isCompleted;
	String description;
	Quest.Id id;
	
	
	public Quest(Quest.Id id, String name, String description) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.isActive = false;
		this.isCompleted = false;
	}
	
	public void startQuest() {
		isActive = true;
	}
	
	public void endQuest() {
		isActive = false;
		isCompleted = true;
		RPG_UI.player.activeQuest.remove(this);
	}
}
