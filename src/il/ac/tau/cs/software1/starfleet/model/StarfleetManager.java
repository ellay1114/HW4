package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StarfleetManager {

    /**
     * Returns a list containing string representation of all fleet ships,
     * sorted in descending order by fire power, and then in descending order by
     * commission year, and finally in ascending order by name
     */
    public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear(Collection<Spaceship> fleet) {
        List<Spaceship> sortedShips = new ArrayList<>(fleet);

        Collections.sort(sortedShips, (a, b) -> {
            int result = Integer.compare(b.getFirePower(), a.getFirePower());
            if (result != 0) {
                // From highest to lowest
                return result;
            }

            result = Integer.compare(b.getCommissionYear(), a.getCommissionYear());
            if (result != 0) {
                // From latest to earliest
                return result;
            }

            // Ascending order by name
            return a.getName().compareTo(b.getName());
        });

        return sortedShips.stream().map(Spaceship::toString).toList();
    }

    /**
     * Returns a map containing ship type names as keys (the class name) and the
     * number of instances created for each type as values
     */
    public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
        return fleet.stream()
                .collect(Collectors.groupingBy(
                        spaceship -> spaceship.getClass().getSimpleName(),
                        Collectors.summingInt(spaceship -> 1)));
    }

    /**
     * Returns the total annual maintenance cost of the fleet (which is the sum
     * of maintenance costs of all the fleet's ships)
     */
    public static int getTotalMaintenanceCost(Collection<Spaceship> fleet) {
        return fleet.stream().mapToInt(Spaceship::getAnnualMaintenanceCost).sum();
    }

    /**
     * Returns a set containing the names of all the fleet's weapons installed
     * on any ship
     */
    public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
        return fleet.stream()
                .filter(spaceship -> spaceship instanceof myAbstractBattleship)
                .flatMap(battleship -> ((myAbstractBattleship) battleship).getWeapon().stream())
                .map(Weapon::getName)
                .collect(Collectors.toSet());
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
        return (float)sumOfAges / numberOfOfficers;
    }

    /*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
     */
    public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
        return fleet.stream()
                .map(spaceship -> Map.entry(spaceship, getOfficers(spaceship.getCrewMembers())))
                .filter(entry -> !entry.getValue().isEmpty())
                .map(entry -> Map.entry(getHighestRanking(entry.getValue()), entry.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    private static Officer getHighestRanking(Set<Officer> officers) {
        return officers.stream().max((a, b) -> a.getRank().compareTo(b.getRank())).orElse(null);
    }

    private static Set<Officer> getOfficers(Set<? extends CrewMember> crewMembers) {
        return crewMembers.stream()
                .filter(member -> member instanceof Officer)
                .map(member -> (Officer) member)
                .collect(Collectors.toSet());
    }

    /*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
     */
    public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
        return fleet.stream()
                .flatMap(spaceship -> getOfficers(spaceship.getCrewMembers()).stream())
                .filter(officer -> officer != null)
                .collect(Collectors.groupingBy(
                        officer -> officer.getRank(),
                        Collectors.summingInt(officer -> 1)))
                .entrySet()
                .stream()
                .sorted((entry1, entry2) -> {
                    int result = entry1.getValue().compareTo(entry2.getValue());
                    if (result != 0) {
                        // Sort by the number of officers
                        return result;
                    }

                    // Sort by rank in ascending order
                    return entry1.getKey().compareTo(entry2.getKey());
                })
                .toList();
    }

}
