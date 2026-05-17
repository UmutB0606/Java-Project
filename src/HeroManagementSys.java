import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class HeroManagementSys {
	private static ArrayList<Hero> heroes = new ArrayList<>();
	public static HashSet<Mission> uniqueMissions = new HashSet<>();
	
	/*public static void addHero_old() { //Adds one single hero, doesn't get multiple of them like in the lab guides
	//I also wrote the method without an argument, but the UML diagram has Hero h as an argument
		Scanner sc = new Scanner(System.in); 
		String answer; //User choice between mage/warrior
		
		System.out.printf("Which type of hero would you like to add?(Mage/Warrior): ");
		answer = sc.next();
		if(answer.equalsIgnoreCase("Mage")) {
			Mage m = new Mage();
			m.getInput();
			heroes.add(m);
		}
		else if(answer.equalsIgnoreCase("Warrior")) {
			Warrior w = new Warrior();
			w.getInput();
			heroes.add(w);
		}
	}*/
	
	public static boolean isHeroExists(String name) {
		for (Hero h : heroes) {
			if (h.getName().equalsIgnoreCase(name))
				return true;
		}
		return false;
	}
	
	public static void addHero(Hero h) {
		if (h != null) {
            heroes.add(h);
            if (h.getActiveMission() != null) {
                uniqueMissions.add(h.getActiveMission());
            }
        }	
	}
	
	
	
	public static ArrayList<Hero> getHeroes() {
		return heroes;
	}



	public static Hero searchHero(String name) {
		Hero h = null;
		
		for(int i = 0; i < heroes.size(); i++) {
			if(heroes.get(i).getName().equals(name))
				h = heroes.get(i);
		}
		return h;
	}
	
	public static Hero deleteHero(String name) {
		/*In the original UML diagram the method return boolean
		I added another deleteHero method returning boolean under this version*/
		Hero h = null;
		for(int i = 0; i < heroes.size(); i++) {
			if(heroes.get(i).getName().equals(name))
				h = heroes.remove(i);
		}
		
		return h;
	}
	/* 
	  public static boolean deleteHero_v2(String name) {//In the original UML diagram the method return boolean
		for(int i = 0; i < heroes.size(); i++) {
			if(heroes.get(i).getName().equals(name)){
				heroes.remove(i);
				return true;
			}	 
		}
		
		return false;
	}
	  
	 */
	
	public static String displayHeroes() {
		String output = "";
		for(int i = 0; i < heroes.size(); i++) {
			output += heroes.get(i).toString() + "\n";
		}
		
		return output;
	}
	
	public static double calculateTotalMissionRewards() {
		double total = 0;
		for(int i = 0; i < heroes.size(); i++) {
			total += heroes.get(i).getActiveMission().getReward();
		}
		
		return total;
	}
	
	public static String getHeroesByType(String type) {
	    String output = "--- " + type + " List ---\n";
	    boolean found = false;
	    for (Hero h : heroes) {
	        if (type.equalsIgnoreCase("Mage") && h instanceof Mage) {
	            output += h.toString() + "\n";
	            found = true;
	        } else if (type.equalsIgnoreCase("Warrior") && h instanceof Warrior) {
	            output += h.toString() + "\n";
	            found = true;
	        }
	    }
	    return found ? output : "No " + type + "s found in the system.";
	}
}
