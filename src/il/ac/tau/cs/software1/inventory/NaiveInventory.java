package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] items;
	private int count;

	public NaiveInventory() {
		this.items = new Collectible[INITIAL_CAPACITY];
		this.count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (this.count == this.items.length) {
			Collectible[] newItems = new Collectible[this.items.length * 2];
			for (int i = 0; i < this.count; i++) {
				newItems[i] = this.items[i];
			}
			this.items = newItems;
		}
		this.items[this.count] = collectible;
		this.count++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.0f;
		for (int i = 0; i < this.count; i++) {
			totalWeight += this.items[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return this.count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return this.items;
	}
}
