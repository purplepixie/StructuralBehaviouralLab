package lab3.messaging;

public class MessagingSystem {

	public static void main(String[] args) {
		MessageStore store = new MessageStore();

		/* the old method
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
		*/
		
		// now let's work with observers instead...
		Client bob = new HumanClient("bob", store);
		store.attach(bob); // see Client code - we could do this automatically
		bob.send("is anyone there?");
		
		Client alice = new HumanClient("alice", store);
		bob.send("Hellloooo....?"); // does alice receive this? No as she is not subscribed
		
		store.attach(alice);
		
		bob.send("Hello alice!");
		
		Client innocentAI = new ComputerClient("Innocent AI", store);
		store.attach(innocentAI);
		
		alice.send("Hello from Alice!");
		
		store.detach(bob);
		
		alice.send("What's it like in SE world?");
		
	}

}
