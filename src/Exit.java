public class Exit extends Room {

    public Exit() {
        super("Freezing Mountain Range", "Endless white peaks stretch as far as you can see.");
    }

    @Override
    public void enter(Player player) {
        System.out.println("Congratulations " + player.getName() + ", you've escaped the Burning Lizard Dungeon! You escaped with " + player.getGold() + " gold! You are now entering the Freezing Mountain Range.");
        System.out.println(getDescription() + " The fresh mountain air fills your lungs. You feel alive again.");
        player.heal(player.getMaxHitPoints());
        System.out.println("The freezing wind bites at you...");
        player.takeDamage(2);
        System.out.println("A gust of icy wind hits you...");
        player.takeDamage(3);
        System.out.println("Your fingers start going numb...");
        player.takeDamage(4);
        System.out.println("You traded a burning dungeon for a frozen mountain. Out of the fire, into the freezer. The End.");
    }
}
