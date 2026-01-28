package lab3.messaging;

import java.util.ArrayList;
import java.util.List;

public class MessageStore {
	private List<Message> messages = new ArrayList<Message>();
	
	public void add(Message m) {
		messages.add(m);
	}
	
	public List<Message> getAll() {
		return messages;
	}
	
	public int getCount() {
		return messages.size();
	}
}
