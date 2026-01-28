package lab3.displays;

public interface DisplayInterface {
	public void sendToDisplay(String message);
	public void sendToDisplay(String[] messages);
	public boolean isOn();
	public void turnOn();
	public void turnOff();
}
