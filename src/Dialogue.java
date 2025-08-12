import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;

public class Dialogue {
	Npc[] npc;
	//Speak[][] speak;
	Speak[][] text, storedText;
	String[] storedButtons;
	boolean[] enabledButtons;
	JButton[] buttons;
	
	boolean isTextDone = false, isNpcStored = false, isTextStored = false, areButtonsStored = false, isPositionStored = false, isUiStored = false;
	Npc[] storedNpc;
	int nameIndex = 0; //name displayed
	int textIndex = 0; //set of dialogues
	int dialogueIndex = 0; //amount of dialogues of a npc
	CallFunction[] nextPosition;
	PlayerPosition storedPosition;
	uiName storedUi;
	
	//"..." allows empty arguments
	public Dialogue(Npc[] npc, Speak[][] text, CallFunction... nextPosition){
		this.npc = npc;
		this.text = text;
		this.nextPosition = nextPosition;
		this.buttons = new JButton[] {
				RPG_UI.button1,
				RPG_UI.button2,
				RPG_UI.button3,
				RPG_UI.button4
		};
	}

	public void start(Npc[] npcs, Speak[][] texts){
		npc[nameIndex].changeFace(texts[textIndex][dialogueIndex].getFace());
		RPG_UI.npcImage.setIcon(new ImageIcon(new ImageIcon(npcs[nameIndex].expression).getImage().getScaledInstance(RPG_UI.npcBoxSize[1], RPG_UI.npcBoxSize[0], Image.SCALE_DEFAULT)));
		RPG_UI.nameBox.setText(npcs[nameIndex].name);
		RPG_UI.prepareText(texts[textIndex][dialogueIndex].getString());
		dialogueIndex++;
		
		if(dialogueIndex == texts[textIndex].length){
			dialogueIndex = 0;
			textIndex++;
			nameIndex++;
			if (textIndex > texts.length) {
				textIndex = texts.length;
				System.out.println("text" + textIndex);
			}
			if (nameIndex > npcs.length) {
				nameIndex = npcs.length;
				System.out.println("name" + nameIndex);
			}
			
		}
		
		if (textIndex == texts.length){
			System.out.print("done");
			isTextDone = true;
			RPG_UI.position = this.storedPosition;
			RPG_UI.button1.setText(storedButtons[0]);
			RPG_UI.button2.setText(storedButtons[1]);
			RPG_UI.button3.setText(storedButtons[2]);
			RPG_UI.button4.setText(storedButtons[3]);
			System.out.println(storedUi);
			RPG_UI.changeUi(storedUi);
			for(int i = 0; i < buttons.length; i++) {
				buttons[i].setEnabled(enabledButtons[i]);
			}
			
			System.out.print("Execute");
			try {
				
				this.nextPosition[0].execute();
			}catch(ArrayIndexOutOfBoundsException e) {
				
			}
			
			
		}

	}

	public void init(){
		System.out.println("dialogue initialized");
		try {
			if (!isTextDone) {
				if (!isNpcStored && !isTextStored && !isPositionStored && !areButtonsStored && !isUiStored){
					System.out.println("Storring...");
					this.storedUi = RPG_UI.currentUi;
					this.storedPosition = RPG_UI.position;
					this.storedNpc = npc;
					this.storedText = text;
					this.enabledButtons = getButtonStatus();
					System.out.print(buttons.length);
					storedButtons = new String[] {RPG_UI.button1.getText(), RPG_UI.button2.getText(), RPG_UI.button3.getText(), RPG_UI.button4.getText()};
					isNpcStored = true;
					isTextStored = true;
					isPositionStored = true;
					areButtonsStored = true;
					isUiStored = true;
					System.out.println(RPG_UI.currentUi);
					RPG_UI.changeUi(uiName.DIALOGUE_UI);
					System.out.println(RPG_UI.currentUi);
					RPG_UI.position = PlayerPosition.IN_DIALOGUE;
					RPG_UI.continueButton();
				}
				System.out.println("Dialogue started");
				this.start(storedNpc, storedText);
			}else {
				System.out.print("Text is done " + isTextDone);
				return;
			}
		}catch(Exception e) {
			System.out.println("Error catched" + dialogueIndex + textIndex + nameIndex);
			if (textIndex == this.text.length){
				isTextDone = true;
				//System.out.print("done");
			}
			e.printStackTrace();
			System.out.println(e);
		}
	}
	
	public boolean[] getButtonStatus() {
		boolean[] buttonStatus = {false, false, false, false};
		for(int i = 0; i < this.buttons.length; i++) {
			System.out.print("i is: " + i);
			
			if(this.buttons[i].isEnabled()) {
				System.out.print("true");
				buttonStatus[i] = true;
			}else {
				System.out.print("false");
				buttonStatus[i] = false;
			}
			
		}
		return buttonStatus;
	}
}