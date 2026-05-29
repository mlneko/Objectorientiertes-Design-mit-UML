public class Player extends Character {

	private int potionsCount;

	public Player(String name, int health) {
		super(name, health);
		this.potionsCount = 0;
	}

	public int getPotionsCount() {
		return potionsCount;
	}

	public void useItem(Item item) {
		item.use(this);
		potionsCount++;
	}
}
