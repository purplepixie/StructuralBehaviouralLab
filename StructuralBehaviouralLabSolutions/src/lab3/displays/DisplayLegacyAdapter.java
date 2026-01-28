package lab3.displays;

public class DisplayLegacyAdapter {
	private DisplayInterface display;
	
	public DisplayLegacyAdapter(DisplayInterface display) {
		this.display = display;
	}
	
	public void legacyDisplay(char[][] chars) {
		int lines = chars.length;
		String[] message = new String[lines];
		for(int i=0; i<lines; ++i) {
			message[i] = new String(chars[i]);
		}
		display.sendToDisplay(message);
	}
}
