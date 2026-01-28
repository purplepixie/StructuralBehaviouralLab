package lab3.displays;

public abstract class DisplayDecorator implements DisplayInterface{
	protected DisplayInterface display;
	
	public DisplayDecorator(DisplayInterface display) {
		this.display = display;
	}

	@Override
	public void sendToDisplay(String message) {
		display.sendToDisplay(message);
		
	}

	@Override
	public void sendToDisplay(String[] messages) {
		display.sendToDisplay(messages);
		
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
