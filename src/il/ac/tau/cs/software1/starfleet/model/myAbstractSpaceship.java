package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

abstract class myAbstractSpaceship implements Spaceship {

    private final String name;
    private final int commissionYear;
    private final float maximalSpeed;
    private final Set<? extends CrewMember> crewMembers;

    private static final int DEFAULT_FIRE_POWER = 10;

    public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "\n"
                + "\tName=" + getName() + "\n"
                + "\tCommissionYear=" + getCommissionYear() + "\n"
                + "\tMaximalSpeed=" + getMaximalSpeed() + "\n"
                + "\tFirePower=" + getFirePower() + "\n"
                + "\tCrewMembers=" + getCrewMembers().size() + "\n"
                + "\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.name);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof myAbstractSpaceship)) {
            return false;
        }
        myAbstractSpaceship other = (myAbstractSpaceship) obj;
        return Objects.equals(this.name, other.name);
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getCommissionYear() {
        return this.commissionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return this.maximalSpeed;
    }

    @Override
    public int getFirePower() {
        return DEFAULT_FIRE_POWER;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return this.crewMembers;
    }
}
