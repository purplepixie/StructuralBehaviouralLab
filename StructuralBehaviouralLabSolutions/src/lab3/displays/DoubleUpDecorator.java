package lab3.displays;

public class DoubleUpDecorator extends DisplayDecorator {

	public DoubleUpDecorator(DisplayInterface display) {
		super(display);
	}
	
	@Override
	public void sendToDisplay(String message) {
		super.sendToDisplay(message.toUpperCase());
	}
	
	@Override
	public void sendToDisplay(String[] messages) {
		String[] ucmessages = new String[messages.length];
		for(int i=0; i<messages.length; ++i) {
			ucmessages[i]=messages[i].toUpperCase();
		}
	}

}
