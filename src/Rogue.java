public class Rogue extends Player {

    public Rogue(String name) {
        super(name, "A quick-fingered thief who never used the front door. They're light on their feet and even lighter on morals. Clink-clink-clink, watch out for your coin purse!", 30, 10, 20, 12, 16, 4);
    }

    @Override
    public void useAbility(GameCharacter target) {
        System.out.println(getName() + " vanishes from sight and stabs " + target.getName() + " from behind!");
        target.takeDamage(getAttack() + getDex()/2);
    }

    @Override
    public String getAbilityName() {
        return "Sneak Attack";
    }
}
