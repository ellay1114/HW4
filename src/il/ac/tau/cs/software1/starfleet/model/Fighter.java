package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A fighter: a small and fast battleship.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Fighter extends myAbstractBattleship {

    private static final int BASE_COST = 2500;
    private static final int ENGINE_COST_PER_SPEED_UNIT = 1000;

    public Fighter(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers, weapons);
    }

    @Override
    public int getAnnualMaintenanceCost() {
        int weaponsCost = this.getWeapon().stream().mapToInt(Weapon::getAnnualMaintenanceCost).sum();
        int enginesCost = (int) (ENGINE_COST_PER_SPEED_UNIT * getMaximalSpeed());
        return BASE_COST + weaponsCost + enginesCost;
    }
}
