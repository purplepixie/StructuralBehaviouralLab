package lab3.displays;

public class ShoutingDecorator extends DisplayDecorator {

	public ShoutingDecorator(DisplayInterface display) {
		super(display);
	}
	
	@Override
	public void sendToDisplay(String message) {
		super.sendToDisplay(message);
		super.sendToDisplay(message);
	}
	
	@Override
	public void sendToDisplay(String[] messages) {
		super.sendToDisplay(messages);
		super.sendToDisplay(messages);
	}

}
