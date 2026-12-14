public class Dragon extends Enemy implements Negotiable {

    public Dragon() {
        super("Fifi the Fire Dragon", "A massive dragon lies coiled on a mountain of gold, one eye already open. It has been expecting you.", 70, 20, 6, 18, 18, 8);
    }

    @Override
    public void takeTurn(Player target) {
        double chance = Math.random();
        if (chance < 0.15) {
            System.out.println("Fifi sucks up all the air in the room and breathes out a scorching hot fire at you!");
            target.takeDamage(getAttack() + getStr()/3);
        }
        else if (chance < 0.3) {
            System.out.println("Fifi gets distracted with her shiny mound of coins. She ignores you to count her gold.");
        }
        else if (chance < 0.45) {
            System.out.println("Fifi is sick of " + target.getName() + "'s squirmy movement and blows you across the room with her wings!");
            target.takeDamage(3);
        }
        else if (chance < 0.6) {
            System.out.println("Fifi thinks " + target.getName() + " needs to speak up, so she demonstrates her mighty roar to you!");
        }
        else {
            System.out.println("Fifi thinks " + target.getName() + " is an annoyance and claws at you!");
            dealDamage(target);
        }
    }

    @Override
    public boolean negotiate(Player player) {
        int result = player.rollPersuasion();
        int difficulty = 8 + getWis() / 2;
        if (result >= difficulty) {
            System.out.println("Fifi is amused at " + player.getName() + "'s audacity and lets them go if they drop all of their gold.");
            return true;
        } else {
            System.out.println("Fifi is appalled at " + player.getName() + "'s audacity!");
            return false;
        }
    }
}