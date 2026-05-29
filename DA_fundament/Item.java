public class Item {

	private String name;
	private int healValue;

	public Item(String name, int healValue) {
		this.name = name;
		this.healValue = healValue;
	}

	public String getName() {
		return name;
	}

	public int getHealValue() {
		return healValue;
	}

	public void use(Character target) {
		target.heal(healValue);
	}

	@Override
	public String toString() {
		return name + " (+" + healValue + " Leben)";
	}
}
