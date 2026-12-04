package il.ac.tau.cs.software1.inventory;

import il.ac.tau.cs.software1.components.IComponent;
import il.ac.tau.cs.software1.math.Vector2;

/*
 * A component that gives its owner an Inventory with a weight limit (Question 7).
 */
public class InventoryComponent implements IComponent {

	// Collected objects are not destroyed. They are moved here, far outside of the screen.
	private static final Vector2 INVENTORY_POSITION = new Vector2(-100.0f, -100.0f);

	// Default maximum weight limit (10 kg)
	private static final float INITIAL_MAX_WEIGHT = 10.0f;

	// Holds the component's inventory, initialized to a new NaiveInventory
	private Inventory inventory = new NaiveInventory();
	// Holds the current maximum weight limit, initialized to INITIAL_MAX_WEIGHT
	private float maxWeight = INITIAL_MAX_WEIGHT;

	// Returns the Inventory stored in this component
	public Inventory getInventory() {
		return inventory;
	}

	// Returns the off-screen position constant where collected objects are moved
	public Vector2 getInventoryPosition() {
		return INVENTORY_POSITION;
	}

	// Returns the current maximum weight limit
	public float getMaxWeight() {
		return maxWeight;
	}

	// Updates the maximum weight limit (this.maxWeight refers to the field, maxWeight to the parameter)
	public void setMaxWeight(float maxWeight) {
		this.maxWeight = maxWeight;
	}
}