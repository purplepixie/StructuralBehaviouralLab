package lab3.displays;

public class BrokenDecorator extends DisplayDecorator {

	public BrokenDecorator(DisplayInterface display) {
		super(display);
	}
	
	@Override
	public void sendToDisplay(String message) {
		System.out.println("phut");
	}
	
	@Override
	public void sendToDisplay(String[] messages) {
		sendToDisplay("it does not matter what goes here!");
	}

}
