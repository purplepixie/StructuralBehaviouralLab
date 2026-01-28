package lab3.messaging;

public class ComputerClient extends Client {

	public ComputerClient(String name, MessageStore store) {
		super(name, store);
	}
	
	@Override
	public void checkMessages() {
		System.out.println(name+" is AI eating all new messages");
		super.checkMessages();
	}

}
