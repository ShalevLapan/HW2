package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	// Starting capacity of the internal array when a new inventory is created
	private static final int INITIAL_CAPACITY = 100;

	// Array holding the collected items (may have unused null slots at the end)
	private Collectible[] collArr;
	// Tracks how many items are actually stored in collArr (also the next free index)
	private int count;

	// Constructor: runs when creating a new NaiveInventory()
	public NaiveInventory() {
		// Allocate the backing array with room for 100 items (all start as null)
		this.collArr = new Collectible[INITIAL_CAPACITY];
		// Start with 0 items stored
		this.count = 0;
	}

	// Adds a new Collectible item to the inventory
	@Override
	public void collect(Collectible collectible) {
		// Check if the array is completely full before inserting
		if (count == collArr.length) {
			// Create a new array with double the current capacity
			Collectible[] bigger = new Collectible[collArr.length * 2];
			// Copy all existing items into the new array in the exact same order
			for (int i = 0; i < count; i++) {
				bigger[i] = collArr[i];
			}
			// Point collArr to the new, larger array
			collArr = bigger;
		}
		// Place the new item into the next free slot
		collArr[count] = collectible;
		// Increase the count of stored items by 1
		count++;
	}

	// Calculates and returns the combined weight of all stored items
	@Override
	public float getTotalWeight() {
		// Running sum of weights, initialized to 0.0 (float literal)
		float total = 0.f;
		// Loop only up to count (not collArr.length) so we skip unused null slots
		for (int i = 0; i < count; i++) {
			// Add the current item's weight to the running total
			total += collArr[i].getWeight();
		}
		// Return the final combined weight
		return total;
	}

	// Returns how many items are currently stored in the inventory
	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the backing Collectible[] array field itself
	public Collectible[] getCollArr() {
		return collArr;
	}
}