package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored

	private int count=0;
	private Collectible [] items =new Collectible[INITIAL_CAPACITY];
	public NaiveInventory() {
		// TODO: implement
	}

	@Override
	public void collect(Collectible collectible) {
		if(count<items.length){
			items[count]=collectible;
			count++;
		}
		else{
			Collectible [] temp=new Collectible[items.length*2];
			for(int i=0;i<items.length;i++){
				temp[i]=items[i];
			}
			items=temp;
			items[count]=collectible;
			count++;
		}
	}

	@Override
	public float getTotalWeight() {
		float totalWeight=0;
		for(int i=0;i<count;i++){
			totalWeight+=items[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return items;
	}
}
