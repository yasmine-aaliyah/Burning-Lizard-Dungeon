public class Goblin extends Enemy implements Negotiable {

    public Goblin() {
        super("Gobi the Goblin", "A scrawny little creature ambushes you! Watch out for little grabby hands in your pocket!",15, 8, 14, 12, 10, 3);
    }

    @Override
    public void takeTurn(Player target) {
        double chance = Math.random();
        if (chance < 0.2) {
            if (target.spendGold(5)) {
                System.out.println("Gobi snatched 5 gold from your pocket!");
            } else {
                System.out.println("Gobi digs through your pockets and finds... lint. He looks disappointed.");
            }
        }
        else if (chance < 0.5) {
            System.out.println("Gobi the Goblin shrieks at you! " + target.getName() + " almost got their eardrums burst!");
            target.takeDamage(getAttack() + getDex() / 2);
        }
        else {
            System.out.println("Gobi the Goblin swings his dagger at " + target.getName() + "!");
            dealDamage(target);
        }
    }

    @Override
    public boolean negotiate(Player player) {
        int result = player.rollPersuasion();
        int difficulty = 8 + getWis()/2;

        if (result >= difficulty) {
            System.out.println("Gobi will tell " + player.getName() + " the exit for 10 gold!");
            return true;
        }
        else {
            System.out.println("Gobi refuses to be tricked!");
            return false;
        }
    }

}