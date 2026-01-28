package lab3.displays;

public class BoomBoxDecorator extends DisplayDecorator {

	public BoomBoxDecorator(DisplayInterface display) {
		super(display);
	}
	
	@Override
	public void sendToDisplay(String message) {
		System.out.println("<GROUND SHAKING>");
		super.sendToDisplay(message);
	}
	
	@Override
	public void sendToDisplay(String[] messages) {
		System.out.println("<GROUND SHAKING>");
		super.sendToDisplay(messages);
	}

}
