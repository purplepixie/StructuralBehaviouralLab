package lab3.messaging;

import java.util.List;

public abstract class Client implements MessageObserver {
	protected String name = "";
	private int lastCount = 0;
	private MessageStore store;
	
	public Client(String name, MessageStore store) {
		this.name = name;
		this.store = store;
		//store.attach(this); // we *could* register ourselves automatically but for demo we won't
	}
	
	public void checkMessages() {
		if (store.getCount() > lastCount) {
			List<Message> msgs = store.getAll();
			for(int i=lastCount; i<msgs.size(); ++i) {
				System.out.println("<< "+name+" << "+msgs.get(i).get());
			lastCount = msgs.size();
			}
		}
	}
	
	public void send(String msg) {
		store.add(new Message(msg));
	}

	@Override
	public void update(Message message) {
		// this is default behaviour - we could override it in concrete sub-classes
		System.out.println("!< "+name+" !< "+message.get());
	}
}
