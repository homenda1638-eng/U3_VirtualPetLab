// Part B

public class VirtualPetB {
    private String name;
    private int energyLevel;
    private int happinessLevel;
    private int ageYears;
    private int ageMonths;
    private int weight;

    public VirtualPetB(String name) {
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

    public void feed(Food other) {
        energyLevel += other.getEnergyIncrease();
        if (energyLevel > 10) {
            energyLevel = 10;
        }
        happinessLevel += other.getHappinessIncrease();
        if (happinessLevel > 10) {
            happinessLevel = 10;
        }
        if (happinessLevel < 0) {
            happinessLevel = 0;
        }
        weight += other.getWeightGain();
    }

    public boolean play(Game other) {
        boolean winner = other.isWinner();
        if (winner) {
            happinessLevel += other.getHappinessIncr();
            if (happinessLevel > 10) {
                happinessLevel = 10;
            }
        } else {
            happinessLevel -= other.getHappinessIncr();
            if (happinessLevel < 0) {
                happinessLevel = 0;
            }
        }
        weight -= other.getWeightDecr();
        if (weight < 5) {
            weight = 5;
        }

        return winner;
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