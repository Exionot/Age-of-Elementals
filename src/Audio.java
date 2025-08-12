import java.io.File;


import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

public class Audio {
	public enum Id{
		UI_CLICK,
		WEAPON_SWAP,
		ARMOR_EQUIP,
		CHARACTER_CREATION_BGM,
		WAGLI_VILLAGE_BGM, 
		BAG_CLOSE, 
		BAG_OPEN, 
		DISCARD_ITEM, 
		POTION_DRINK, 
		CHANGE_LOCATION
	}
	Clip clip;
	float prevVolume;
	float currentVolume;
	FloatControl fc;
	boolean isMuted;
	
	public Audio(String url) {
        try {
        	File file = new File(url);
        	AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
        	clip = AudioSystem.getClip();
            clip.open(audioStream);
            fc = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
            
        }catch(Exception e) {
        	
        }
	}
	
	public void play() {
		clip.setFramePosition(0);
		clip.start();
	}
	
	public void stop() {
		clip.stop();
	}
	
	public void loop() {
		clip.loop(Clip.LOOP_CONTINUOUSLY); 
	}

	public void volUp() {
		currentVolume += 1.0f;
		if(currentVolume > 6.0f) {
			currentVolume = 6.0f;
		}
		fc.setValue(currentVolume);
	}

	public void volDown() {
		currentVolume -= 1.0f;
		if(currentVolume > -80.0f) {
			currentVolume = -80.0f;
		}
		fc.setValue(currentVolume);
	}
	
	public void volSet(float i) {
		currentVolume += i * 	1.0f;
		if(currentVolume > 6.0f) {
			currentVolume = 6.0f;
		}
		fc.setValue(currentVolume);
	}
}
