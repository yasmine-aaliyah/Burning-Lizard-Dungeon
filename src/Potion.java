public class Potion extends Item {
    private int healAmount;

    public Potion(String name, String description, int healAmount) {
        super(name, description);
        this.healAmount = healAmount;
    }

    @Override
    public void use(Player player) {
        System.out.println("You drank a health potion!");
        player.heal(healAmount);
    }
}