import java.util.Scanner;

public class Warrior extends Hero{
	private int physicalStrenght;

	public Warrior() {
		super();
	}

	public Warrior(String name, int level, Mission activeMission, int physicalStrenght) {
		super(name, level, activeMission);
		this.physicalStrenght = physicalStrenght;
	}

	public double calculatePower() {
		return physicalStrenght * 2; //??
	}
	
	/*public void getInput() {
		Scanner sc = new Scanner(System.in);
		
		super.getInput();
		
		System.out.println("Enter physical strength: ");
		physicalStrenght = sc.nextInt();
	}*/

	@Override
	public String toString() {
		return super.toString() + "Type of Hero -> Warrior\n"+"Physical Strength = " + physicalStrenght +"\n\n";
	}
	
	
}
