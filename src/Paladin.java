public class Paladin extends Player {

    public Paladin(String name) {
        super(name, "A brave knight in heavy armour, sworn to protect the innocent. They believe every problem can be solved with faith and violence. A clank-clank-clank sound follows them as they walk.", 40, 20, 8, 8, 10, 7);
    }

    @Override
    public void useAbility(GameCharacter target) {
        System.out.println(getName() + " smites " + target.getName() + " with forces of The Twelve Peers!");
        target.takeDamage(getAttack() + getStr()/2);
    }
}
