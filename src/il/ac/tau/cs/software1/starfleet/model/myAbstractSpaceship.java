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

}
