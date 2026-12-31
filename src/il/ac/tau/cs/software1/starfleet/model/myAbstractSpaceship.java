package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public abstract  class myAbstractSpaceship implements Spaceship {
    private String name;
    private int commissionYear;
    private float maxSpeed;
    private Set<? extends CrewMember> crewMembers;

    private static final int FIRE_POWER = 10;

    public myAbstractSpaceship(String name, int commissionYear, float maxSpeed, Set<? extends CrewMember> crew) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maxSpeed = maxSpeed;
        this.crewMembers = crew;
    }

    @Override
    public float getMaximalSpeed() {
        return maxSpeed;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return crewMembers;
    }

    @Override
    public int getFirePower() {
        return FIRE_POWER;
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
    public boolean equals(Object other) {
        if (other instanceof myAbstractSpaceship abstractSpaceship) {
            return this.name.equals(abstractSpaceship.name);
        }

        return false;
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "\n\tName=" + getName() + "\n\tCommissionYear=" + getCommissionYear()
                + "\n\tMaximalSpeed=" + getMaximalSpeed() + "\n\tFirePower=" + getFirePower() + "\n\tCrewMembers="
                + getCrewMembers().size() + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }
}
