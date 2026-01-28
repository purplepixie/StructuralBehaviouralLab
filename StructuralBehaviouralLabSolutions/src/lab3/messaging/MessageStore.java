package lab3.messaging;

import java.util.ArrayList;
import java.util.List;

public class MessageStore implements MessageObserverSubject {
	private List<Message> messages = new ArrayList<Message>();
	private List<MessageObserver> observers = new ArrayList<MessageObserver>();
	
	public void add(Message m) {
		messages.add(m);
		notify(m); // tell our observers
	}
	
	public List<Message> getAll() {
		return messages;
	}
	
	public int getCount() {
		return messages.size();
	}

	@Override
	public void attach(MessageObserver observer) {
		if (!observers.contains(observer))
			observers.add(observer);
		
	}

	@Override
	public void detach(MessageObserver observer) {
		observers.remove(observer);
		
	}

	@Override
	public void notify(Message message) {
		for(MessageObserver o: observers) {
			o.update(message);
		}
		
	}
}
