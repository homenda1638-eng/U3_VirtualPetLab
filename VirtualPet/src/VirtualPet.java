// Part A

public class VirtualPet {
    private String name;
    private int energyLevel;
    private int happinessLevel;
    private int ageYears;
    private int ageMonths;
    private int weight;

    public VirtualPet(String name) {
        this.name = name;
        weight = 5;
    }

    public String toString() {
        return name + "'s information: " +
                "\nEnergy: " + energyLevel +
                "\nHappiness: " + happinessLevel +
                "\nWeight: " + weight +
                "g\nAge: " + ageMonths + " months and " + ageYears + " years";
    }

    public void feed() {
        energyLevel += 1;
        if (energyLevel > 10) {
            energyLevel = 10;
        }
        weight += 1;
    }

    public void play() {
        happinessLevel += 1;
        if (happinessLevel > 10) {
            happinessLevel = 10;
        }
        weight -= 1;
        if (weight < 5) {
            weight = 5;
        }
    }

    public void updateStatus() {
        happinessLevel -= 1;
        if (happinessLevel < 0) {
            happinessLevel = 0;
        }
        energyLevel -= 1;
        if (energyLevel < 0) {
            energyLevel = 0;
        }
        ageMonths += 1;
        if (ageMonths == 12) {
            ageMonths -= 12;
            ageYears += 1;
        }
    }

    public String getName() {
        return name;
    }

    public int getEnergyLevel() {
        return energyLevel;
    }

    public int getHappinessLevel() {
        return happinessLevel;
    }
}
