package lab3.messaging;

import java.util.List;

public abstract class Client {
	protected String name = "";
	private int lastCount = 0;
	private MessageStore store;
	
	public Client(String name, MessageStore store) {
		this.name = name;
		this.store = store;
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
}
