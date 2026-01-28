package lab3.displays;

public class DotMatrixAdapter implements DisplayInterface {
	private DotMatrixDisplay myDisplay;
	
	public DotMatrixAdapter(DotMatrixDisplay display) {
		myDisplay = display;
	}

	@Override
	public void sendToDisplay(String message) {
		// for a single line we'll stick this into an array
		String[] strings = { message };
		sendToDisplay(strings);
	}

	@Override
	public void sendToDisplay(String[] messages) {
		int lines = messages.length;
		char[][] charData = new char[lines][];
		for(int i=0; i<lines; ++i) {
			charData[i] = messages[i].toUpperCase().toCharArray();
		}
		myDisplay.printCharacters(charData);
	}

	@Override
	public boolean isOn() {
		return true; // dot matrix is always on
	}

	@Override
	public void turnOn() {
		// do nothing
	}

	@Override
	public void turnOff() {
		// do nothing
	}

}
