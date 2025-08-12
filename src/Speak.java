
public class Speak{
	private String textDialogue;
	private Face face;
	
	public Speak(Face expression, String text) {
		this.textDialogue = text;
		this.face = expression;
	}
	
	public String getString() {
		return this.textDialogue;
	}
	
	public Face getFace() {
		return this.face;
	}
}
