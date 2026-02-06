package domain.model;

// Entity
public class Affiliate {

	private final int age;
	private final Plan plan;
	
	public Affiliate(
			final int age,
			final Plan plan) {
		this.age = age;
		this.plan = plan;
	}
	
	public int getAge() {
		return age;
	}
	
	public Plan getPlan() {
		return plan;
	}
	
}
