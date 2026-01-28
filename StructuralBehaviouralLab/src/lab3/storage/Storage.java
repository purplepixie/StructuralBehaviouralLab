package lab3.storage;

import java.util.ArrayList;
import java.util.List;

public abstract class Storage {
	private String name = "";
	private List<Thing> things = new ArrayList<Thing>();
	private List<Storage> innerStores = new ArrayList<Storage>();
	
	public Storage(String name) {
		this.name = name;
	}
	
	public void addThing(Thing t) {
		things.add(t);
	}
	
	public void addInnerStore(Storage s) {
		innerStores.add(s);
	}
	
	private String getIndent(int level) {
		String indent = "";
		for (int i=0; i<level; ++i) {
			indent += "-";
		}
		return indent+" ";
	}
	
	public void printContents(int depth) {
		System.out.println(getIndent(depth)+"Stored within "+name+" are the following things:");
		for(Thing t: things) {
			System.out.println(getIndent(depth)+t.getName());
		}
		System.out.println(getIndent(depth)+"And the following inner storage devices:");
		for (Storage s: innerStores) {
			s.printContents(depth+1);
		}
	}
	
	public void printContents() {
		printContents(0);
	}
}
