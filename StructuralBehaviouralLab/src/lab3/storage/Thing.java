package lab3.storage;

public abstract class Thing {
	private String name;
	private int size;
	private int weight;
	
	public Thing(int size, int weight, String name) {
		this.size = size;
		this.weight = weight;
		this.name = name;
	}
	
	public int getSize() {
		return size;
	}
	
	public int getWeight() {
		return weight;
	}
	
	public String getName() {
		return name;
	}
}
