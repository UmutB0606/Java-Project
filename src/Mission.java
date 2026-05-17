import java.util.Objects;
import java.util.Scanner;

public class Mission {
	private String giver;
	private String location;
	private double reward;
	
	
	
	public Mission() {
		
	}

	public Mission(String giver, String location, double reward) {
		this();
		this.giver = giver;
		this.location = location;
		this.reward = reward;
	}


	public double getReward() {
		return reward;
	}
	
	public String getGiver() {
		return giver;
	}

	public String getLocation() {
		return location;
	}

	public void enterMission() { //I added a new method for adding mission details
		Scanner sc = new Scanner(System.in);
		
		System.out.printf("Enter mission giver: ");
		giver = sc.nextLine();
		
		System.out.printf("Enter mission location: ");
		location = sc.nextLine();
		
		System.out.printf("Enter mission completion reward: ");
		reward = sc.nextDouble();	
	}


	@Override
	public String toString() {
		return "\nGiver=" + giver + "\nLocation=" + location + "\nReward=" + reward + "\n";
	}

	@Override
	public int hashCode() {
		return Objects.hash(giver, location, reward);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Mission other = (Mission) obj;
		return Objects.equals(giver, other.giver) && Objects.equals(location, other.location)
				&& Double.doubleToLongBits(reward) == Double.doubleToLongBits(other.reward);
	}
	
	
	
	
}
