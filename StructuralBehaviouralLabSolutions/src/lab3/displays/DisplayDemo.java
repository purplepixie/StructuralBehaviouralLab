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
		
		// ADAPTERS

		// now let's use an adapter to display string on the dot matrix display
		DotMatrixAdapter dotAdapter = new DotMatrixAdapter(oldDisplay);
		dotAdapter.sendToDisplay(message3);
		
		// and our second adapter to display a char[][] on a new display
		DisplayLegacyAdapter legacyAdapter = new DisplayLegacyAdapter(disp1);
		legacyAdapter.legacyDisplay(message);
		
		// FACADE
		DisplayInterface simple = new SimpleDisplay(disp2);
		simple.turnOff(); // we turn off
		simple.sendToDisplay("This should turn on by magic!");
		
		// DECORATORS
		
		// PATTERN ONE - we create NEW references to the object+decorator
		DisplayInterface boom = new BoomBoxDecorator(disp1);
		boom.sendToDisplay("is this loud?"); // we will use disp1 but we also have a reference to the un-decorated version
		
		// PATTERN TWO - more commonly we can replace (in scope) the reference to the display and the decorator is permanent
		disp2 = new DoubleUpDecorator(disp2);
		disp2 = new ShoutingDecorator(disp2);
		disp2.sendToDisplay("Am I repeating myself, loudly?");
		
	}

}
