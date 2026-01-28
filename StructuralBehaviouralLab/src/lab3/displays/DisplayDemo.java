package lab3.displays;

public class DisplayDemo {

	public static void main(String[] args) {
		
		
		// Old old fashioned displays, display char[][] and only in upper case
		char[][] message = { 
				{ 'D', 'A', 'V', 'E' },
				{ 'I', 'S' },
				{ 'C', 'O', 'O', 'L'}
		};
		
		DotMatrixDisplay oldDisplay = new DotMatrixDisplay();
		oldDisplay.printCharacters(message);
		
		// New fancy displays! All implement the common DisplayInterface
		String message2 = "Negative Ghostrider, the pattern is full";
		
		String[] message3 = { "Design patterns...", "are awesome!" };
		
		DisplayInterface disp1 = new ScreenDisplay();
		disp1.sendToDisplay(message2);
		// Forgot to turn it on!
		disp1.turnOn();
		disp1.sendToDisplay(message2);
		disp1.sendToDisplay(message3);
		
		DisplayInterface disp2 = new LaserDisplay();
		disp2.turnOn();
		disp2.sendToDisplay(message2);

	}

}
