public class Rogue extends Player {

    public Rogue(String name) {
        super(name, "A quick-fingered thief who never used the front door. They're light on their feet and even lighter on morals. Clink-clink-clink, watch out for your coin purse!", 30, 10, 20, 12, 16, 7);
    }

    @Override
    public void useAbility(GameCharacter target) {
        System.out.println(getName() + " smites " + target.getName() + " with forces of The Twelve Peers!");
        target.takeDamage(getAttack() + getStr()/2);
    }
}
