import java.util.HashSet;
import java.util.Scanner;

abstract public class Hero implements IPlayable{
	private String name;
	private int level;
	private Mission activeMission;
	private static int heroCount;
	
	//private HashSet<Mission> missionSet;
	
	
	public Hero() {
		heroCount++;
		//missionSet = new HashSet<>();
	}

	public Hero(String name, int level, Mission activeMission) {
		this();
		this.name = name;
		this.level = level;
		this.activeMission = activeMission;
	}
	
	public abstract double calculatePower(); 

	public String getName() {
		return name;
	}

	public Mission getActiveMission() {
		return activeMission;
	}

	public static int getHeroCount() {
		return heroCount;
	}
	
	/*public void getInput() {
		Scanner sc = new Scanner(System.in);
		
		System.out.printf("Enter hero name: ");
		name = sc.nextLine();
		
		System.out.printf("Enter hero level: ");
		level = sc.nextInt();
		
		System.out.printf("Getting hero active mission info... ");
		Mission m = new Mission();
		m.enterMission();
		
		HeroManagementSys.uniqueMissions.add(m);
				
	}*/

	@Override
	public String toString() {
		//String out = "";
		return "Name=" + name + "\nLevel=" + level + "\n---Active Mission---" + activeMission;
		/*for (Mission m : missionSet) {
            out += " > " + m.toString() + "\n"; //[cite: 7]
        }
    }
    return out + "--------------------------\n";*/
	}
	
	@Override
	public void levelUp() {
		this.level++;
		System.out.println(this.getName() + " leveled up! New level is: " + this.level);
	}
	
}
