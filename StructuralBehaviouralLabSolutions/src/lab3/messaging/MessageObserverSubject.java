package lab3.messaging;

public interface MessageObserverSubject {
	public void attach(MessageObserver observer);
	public void detach(MessageObserver observer);
	public void notify(Message message);
}
