package lab3.displays;

public class LaserDisplay implements DisplayInterface {
	private boolean powerState = false;

	@Override
	public void sendToDisplay(String message) {
		if (isOn())
			System.out.println("*** "+message+" ***");
	}

	@Override
	public void sendToDisplay(String[] messages) {
		for(String m: messages) {
			sendToDisplay(m);
		}
	}
	
	@Override
	public boolean isOn() {
		return powerState;
	}

	@Override
	public void turnOn() {
		powerState = true;
		
	}

	@Override
	public void turnOff() {
		powerState = false;
	}

	

}
