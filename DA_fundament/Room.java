public class Room {

	private String description;
	private Monster monster;
	private Item item;

	public Room(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

	public Monster getMonster() {
		return monster;
	}

	public void setMonster(Monster monster) {
		this.monster = monster;
	}

	public Item getItem() {
		return item;
	}

	public void setItem(Item item) {
		this.item = item;
	}

	public Item takeItem() {
		Item takenItem = item;
		item = null;
		return takenItem;
	}

	public boolean hasLivingMonster() {
		return monster != null && monster.isAlive();
	}
}
