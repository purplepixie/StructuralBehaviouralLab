package lab3.storage;

public abstract class Thing implements Storable {
	private String name;
	private int size;
	private int weight;
	
	public Thing(int size, int weight, String name) {
		this.size = size;
		this.weight = weight;
		this.name = name;
	}
	
	@Override
	public int getSize() {
		return size;
	}
	
	@Override
	public int getWeight() {
		return weight;
	}
	
	public String getName() {
		return name;
	}
}
