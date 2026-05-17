import java.util.Scanner;

public class Mage extends Hero{
	private int manaAbility;

	public Mage() {
		super();
	}

	public Mage(String name, int level, Mission activeMission) {
		super(name, level, activeMission);
	}

	public Mage(String name, int level, Mission activeMission, int manaAbility) {
		super(name, level, activeMission);
		this.manaAbility = manaAbility;
	}
	
	public double calculatePower() {
		return manaAbility * 2; //??
	}
	
	/*public void getInput() {
		Scanner sc = new Scanner(System.in);
		
		super.getInput();
		
		System.out.println("Enter mana ability: ");
		manaAbility = sc.nextInt();
	}*/

	@Override
	public String toString() {
		return super.toString() + "Type of Hero -> Mage\n" +"Mana Ability = " + manaAbility + "\n\n";
	}	
}
