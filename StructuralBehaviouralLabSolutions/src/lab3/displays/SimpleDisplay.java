package lab3.displays;

public class SimpleDisplay implements DisplayInterface {
	private DisplayInterface display;
	
	public SimpleDisplay(DisplayInterface display) {
		this.display = display;
	}

	@Override
	public void sendToDisplay(String message) {
		if (!isOn())
			turnOn();
		display.sendToDisplay(message);
		
	}

	@Override
	public void sendToDisplay(String[] messages) {
		if (!isOn())
			turnOn();
		display.sendToDisplay(messages); // note - we could just loop and use sendToDisplay but
		// CRITICALLY we don't know the internal operation of our display - it could handle 
		// multi lines differently... it's not for us to judge or know, we just provide an interface
	}

	@Override
	public boolean isOn() {
		return display.isOn();
	}

	@Override
	public void turnOn() {
		display.turnOn();
		
	}

	@Override
	public void turnOff() {
		display.turnOff();
		
	}

}
