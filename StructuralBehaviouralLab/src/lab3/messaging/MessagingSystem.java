package lab3.messaging;

public class MessagingSystem {

	public static void main(String[] args) {
		MessageStore store = new MessageStore();

		Client bob = new HumanClient("bob", store);
		bob.send("Is anyone there?");
		bob.send("Guess I'm all alone!");
		bob.checkMessages();
		
		Client alice = new HumanClient("alice", store);
		alice.send("This chat system is weird");
		
		alice.checkMessages();
		bob.checkMessages();
		
		Client innocentAI = new ComputerClient("Innocent AI", store);
		
		bob.checkMessages();
		alice.checkMessages();
		innocentAI.checkMessages();
		
		
	}

}
