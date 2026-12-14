public class Zombie extends Enemy implements Undead {

    public Zombie() {
        super("ZIZI the Zombie", "A shambling corpse lurches toward you, groaning. Something rotten fell off its head on the way, good thing you have the part it lost!", 22, 14, 6, 8, 8, 4);
    }

    @Override
    public void takeTurn(Player target) {
        if (Math.random() < 0.3) {
            System.out.println("ZIZI the Zombie sinks its teeth into " + target.getName() + " and tears off a chunk of flesh!");
            target.takeDamage(getAttack() + getStr()/7);
            heal(3);
        }
        else {
            double bodyPart = Math.random();
            if (bodyPart < 0.33) {
                System.out.println("ZIZI the Zombie is teething on your arm!");
            }
            else if (bodyPart < 0.66) {
                System.out.println("ZIZI the Zombie is teething on your leg!");
            }
            else {
                System.out.println("ZIZI the Zombie is teething on your neck!");
            }
            dealDamage(target);
        }
    }
}