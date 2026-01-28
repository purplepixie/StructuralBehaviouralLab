package lab3.storage;

public class StorageSystem {

	public static void main(String[] args) {
		Storage unit = new StorageUnit("Cheap Self Storage");
		unit.addThing(new Book(1,200,"Top Gun Script in Hardback"));
		
		Storage wardrobe1 = new Wardrobe("Brown Wardrobe");
		Storage wardrobe2 = new Wardrobe("Grey Wardrobe");
		
		wardrobe1.addThing(new HardDrive(3,500,"Ratty old USB-2 drive"));
		
		Storage box = new Box("Cardboard Box");
		
		box.addThing(new Book(1,250,"Design Patterns After Dark"));
		box.addThing(new Book(2,500,"Software Engineering for Dummies - an illustrated guide"));

		wardrobe2.addInnerStore(box);
		
		unit.addInnerStore(wardrobe1);
		unit.addInnerStore(wardrobe2);
		
		unit.printContents();
		
		// Trying our composite pattern
		System.out.println("Weight of all items in box: "+box.getWeight());
		System.out.println("Size of all items in the storage unit: "+unit.getSize());
		System.out.println("Weight of all items in the storage unit: "+unit.getWeight());
	}

}
