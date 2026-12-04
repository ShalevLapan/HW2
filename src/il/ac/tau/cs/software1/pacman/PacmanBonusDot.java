package il.ac.tau.cs.software1.pacman;

import il.ac.tau.cs.software1.components.*;

public class PacmanBonusDot extends PacmanBonus {

	public PacmanBonusDot(PacmanGridComponent initialPosition) {
		super(initialPosition);
		this.imageComponent = new ImageComponent("bonus-dot");
		this.bonusScore = 10;
	}

	// The two methods below belong to the Collectible interface (Question 8)

	// Returns the weight of a bonus dot (1.0)
	@Override
	public float getWeight() {
		return 1.0f;
	}

	// Returns the price of a bonus dot (12.0)
	@Override
	public float getPrice() {
		return 12.0f;
	}
}