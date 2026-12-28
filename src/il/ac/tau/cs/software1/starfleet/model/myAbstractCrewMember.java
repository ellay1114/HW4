package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

abstract class myAbstractCrewMember implements CrewMember {

    private final int age;
    private final int yearsInService;
    private final String name;

    public myAbstractCrewMember(int age, int yearsInService, String name) {
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.name);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof myAbstractCrewMember)) {
            return false;
        }
        myAbstractCrewMember other = (myAbstractCrewMember) obj;
        return Objects.equals(this.name, other.name);
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getAge() {
        return this.age;
    }

    @Override
    public int getYearsInService() {
        return this.yearsInService;
    }
}
