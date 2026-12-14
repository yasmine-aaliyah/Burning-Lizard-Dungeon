public abstract class Player extends GameCharacter {
    private int gold;

    public Player(String name, String description, int maxHitPoints, int str, int dex, int wis, int cha, int attack) {
        super(name, description, maxHitPoints, str, dex, wis, cha, attack);
        this.gold = 0;
    }

    public abstract void useAbility(GameCharacter target);

    public int rollPersuasion() {
        int roll = (int)(Math.random() * 20) + 1;
        int total = roll + getCha() / 2;
        System.out.println(getName() + " rolls a " + roll + " for a total of " + total + "!");
        return total;
    }

    public int getGold() {
        return gold;
    }

    public void addGold(int amount) {
        gold = gold + amount;
        System.out.println("You found " + amount + " gold!");
    }

    public boolean spendGold(int amount) {
        if (gold >= amount) {
            gold = gold - amount;
            return true;
        } else {
            return false;
        }
    }
}