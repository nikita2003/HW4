package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {
    private List<Weapon> weapons;

    public myAbstractBattleship(String name, int commissionYear, float maxSpeed, Set<? extends CrewMember> crew,
            List<Weapon> weapons) {
        super(name, commissionYear, maxSpeed, crew);

        this.weapons = weapons;
    }
    

    public List<Weapon> getWeapon() {
        return weapons;
    }

    @Override
    public int getFirePower() {
        int sumFirePower = super.getFirePower();

        for (Weapon weapon : weapons) {
            sumFirePower += weapon.getFirePower();
        }

        return sumFirePower;
    }

    protected int weaponAnnualCost() {
        int weaponAnnualCost = 0;

        for (Weapon weapon : weapons) {
            weaponAnnualCost += weapon.getAnnualMaintenanceCost();
        }

        return weaponAnnualCost;
    }

    protected int engineAnnualCost(int costPerSpeedUnit) {
        return (int) (costPerSpeedUnit * getMaximalSpeed());
    }

    protected int crewAnnualCost(int costPerCrewMember) {
        return costPerCrewMember * getCrewMembers().size();
    }

    @Override
    public String toString() {
        return super.toString() + "\n\tWeaponArray=" + getWeapon();
    }
}
