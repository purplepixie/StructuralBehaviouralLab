package lab3.messaging;

public class Message {
	private String content = "";
	public Message(String msg) {
		content = msg;
	}
	public String get() {
		return content;
	}
}
