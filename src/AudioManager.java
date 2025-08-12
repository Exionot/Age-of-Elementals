import java.util.HashMap;

public class AudioManager {
	static HashMap<Audio.Id, Audio> audio = new HashMap<>();
	static {
		audio.put(Audio.Id.UI_CLICK, new Audio("resource/audio/UI_CLICK.wav"));
		audio.put(Audio.Id.WEAPON_SWAP, new Audio("resource/audio/WEAPON_SWAP.wav"));
		audio.put(Audio.Id.BAG_OPEN, new Audio("resource/audio/BAG_OPEN.wav"));
		audio.put(Audio.Id.BAG_CLOSE, new Audio("resource/audio/BAG_CLOSE.wav"));
		audio.put(Audio.Id.DISCARD_ITEM, new Audio("resource/audio/DISCARD_ITEM.wav"));
		audio.put(Audio.Id.POTION_DRINK, new Audio("resource/audio/POTION_DRINK.wav"));
		audio.put(Audio.Id.CHANGE_LOCATION, new Audio("resource/audio/CHANGE_LOCATION.wav"));
		
		
		audio.put(Audio.Id.CHARACTER_CREATION_BGM, new Audio("resource/audio/STARTUP_BGM.wav"));
		audio.put(Audio.Id.WAGLI_VILLAGE_BGM, new Audio("resource/audio/WAGLI_VILLAGE_BGM.wav"));
	}
}
