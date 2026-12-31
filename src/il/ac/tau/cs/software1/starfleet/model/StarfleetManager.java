package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		ArrayList<Spaceship> copy = new ArrayList<>(fleet);

		Collections.sort(copy, new Comparator<Spaceship>() {
            @Override
			public int compare(Spaceship a, Spaceship b){
				if(a.getFirePower() != b.getFirePower()){
					return Integer.compare(b.getFirePower(),a.getFirePower());
				} else if(a.getCommissionYear() != b.getCommissionYear()) {
					return Integer.compare(b.getCommissionYear(), a.getCommissionYear());
				}

				return a.getName().compareTo(b.getName()); 
			}
		});

		List<String> result = new ArrayList<>();

		for (Spaceship ship : copy) {
			result.add(ship.toString());
		}
		
		return result;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> counts = new HashMap<>();

		for (Spaceship ship : fleet) {
			String currShipType = ship.getClass().getSimpleName();
			counts.put(currShipType, counts.getOrDefault(currShipType, 0) + 1);
		}

		return counts;
	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int totalMaintenanceCost = 0;
		for (Spaceship ship : fleet) {
			totalMaintenanceCost += ship.getAnnualMaintenanceCost();
		}
		return totalMaintenanceCost;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> weapons = new HashSet<>();

		for (Spaceship ship : fleet) {
			if (ship instanceof myAbstractBattleship battleship) {
				for (Weapon weapon : battleship.getWeapon()) {
					weapons.add(weapon.getName());
				}
			}
		}


		return weapons;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return sumOfAges / (float) (numberOfOfficers);
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> map = new HashMap<>();

		for (Spaceship ship : fleet) {
			Officer highestOfficer = null;

			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer officer) {
					if (highestOfficer == null || officer.getRank().compareTo(highestOfficer.getRank()) > 0) {
						highestOfficer = officer;
					}
				}
			}
			
			if (highestOfficer != null) {
				map.put(highestOfficer, ship);
			}
		}
		
		return map;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> officerCounts = new HashMap<>();

		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer officer) {
					officerCounts.put(officer.getRank(), officerCounts.getOrDefault(officer.getRank(), 0) + 1);
				}
			}
		}

		List<Map.Entry<OfficerRank, Integer>> list = new ArrayList<>(officerCounts.entrySet());

		Collections.sort(list, new Comparator<Map.Entry<OfficerRank, Integer>>() {
			@Override
			public int compare(Map.Entry<OfficerRank, Integer> a, Map.Entry<OfficerRank, Integer> b) {
				int countA = a.getValue();
				int countB = b.getValue();

				if (countA != countB) {
					return Integer.compare(countA, countB);
				}
				return a.getKey().compareTo(b.getKey());
			}
		});

		return list;
	}

}
