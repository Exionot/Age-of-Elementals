
public class NameFormatter {
	static public String formatName(String name) {
		int middleIndex = name.length() / 2;
		int spaceIndex = name.indexOf("", middleIndex);
		
		if(!name.contains(" ")) {
			return "<html>" + name + "</html>";
		}
		
		if(spaceIndex == -1) {
			name = name.substring(0, spaceIndex) + "<br>" + name.substring(spaceIndex + 1);
		}
		
		
		return "<html><p style='text-align:center'>" + name + "</p></html>";
	}
}
