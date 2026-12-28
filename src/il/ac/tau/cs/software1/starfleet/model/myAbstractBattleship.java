package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

abstract class myAbstractBattleship extends myAbstractSpaceship {

    private final List<Weapon> weapons;

    public myAbstractBattleship(String name,
            int commissionYear,
            float maximalSpeed,
            Set<? extends CrewMember> crewMembers,
            List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    @Override
    public String toString() {
        return super.toString() + "\n"
                + "\tWeaponArray=" + getWeapon().toString();
    }

    public List<Weapon> getWeapon() {
        return this.weapons;
    }

    @Override
    public int getFirePower() {
        return super.getFirePower() + weapons.stream().mapToInt(Weapon::getFirePower).sum();
    }

}
