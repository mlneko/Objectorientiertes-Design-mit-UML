public class Monster extends Character {

	private int damageRate;
	private String type;

	public Monster(String name, int health, int damageRate, String type) {
		super(name, health);
		this.damageRate = damageRate;
		this.type = type;
	}

	public int getDamageRate() {
		return damageRate;
	}

	public String getType() {
		return type;
	}

	@Override
	public void attack(Character target) {
		target.takeDamage(damageRate);
	}
}
