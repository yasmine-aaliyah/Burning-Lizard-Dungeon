public class Potion extends Item {
    private int healAmount;

    public Potion(String name, String description, int healAmount) {
        super(name, description);
        this.healAmount = healAmount;
    }

    @Override
    public void use(Player player) {
        System.out.println("You drank a health potion!");
        System.out.println(getDescription());
        player.heal(healAmount);
    }
}