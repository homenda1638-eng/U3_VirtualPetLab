// Part B

public class Game {
    private String name;
    private int happinessIncr;
    private int weightDecr;

    public Game(String name, int happinessIncr, int weightDecr) {
        this.name = name;
        this.happinessIncr = happinessIncr;
        this.weightDecr = weightDecr;
    }

    public boolean isWinner() {
        int coinflip;
        if (Math.random() > 0.5) {
            coinflip = 0;
        } else {
            coinflip = 1;
        }

        if (coinflip == 0) {
            return true;
        } else {
            return false;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHappinessIncr() {
        return happinessIncr;
    }

    public void setHappinessIncr(int happinessIncr) {
        this.happinessIncr = happinessIncr;
    }

    public int getWeightDecr() {
        return weightDecr;
    }

    public void setWeightDecr(int weightDecr) {
        this.weightDecr = weightDecr;
    }
}
