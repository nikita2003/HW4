package il.ac.tau.cs.software1.starfleet.model;

public abstract class myAbstractCrewMember implements CrewMember {
    private int age;
    private int yearsInService;
    private String name;

    public myAbstractCrewMember(int age, int yearsInService, String name) {
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }

    @Override
    public int getAge() {
        return this.age;
    }

    @Override
    public int getYearsInService() {
        return this.yearsInService;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof myAbstractCrewMember abstractCrewMember) {
            return this.name.equals(abstractCrewMember.name);
        }

        return false;
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
}
