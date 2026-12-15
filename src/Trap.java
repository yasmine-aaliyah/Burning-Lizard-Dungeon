public class Trap {
    private int damage;
    private String description;
    private int goldChange;

    public Trap(int damage, int goldChange, String description) {
        this.damage = damage;
        this.goldChange = goldChange;
        this.description = description;
    }

    public int getDamage() {
        return damage;
    }

    public String getDescription() {
        return description;
    }

    public int getGoldChange() {
        return goldChange;
    }
}
