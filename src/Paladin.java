public class Paladin extends Player {
    private int smiteCharges;

    public Paladin(String name) {
        super(name, "A brave knight in heavy armour, sworn to protect the innocent. They believe every problem can be solved with violence. A clank-clank-clank sound follows them as they walk.", 40, 20, 8, 8, 10, 7);
        this.smiteCharges = 2;
    }

    @Override
    public void useAbility(GameCharacter target) {
        if (smiteCharges > 0) {
            System.out.println(getName() + " smites " + target.getName() + " with forces of The Twelve Peers!");
            target.takeDamage(getAttack() + getStr() / 2, "bludgeoning");
            smiteCharges = smiteCharges - 1;
        }
        else {
            System.out.println("You've abused too much of The Twelve Peers' graces!");
        }
    }

    @Override
    public String getAbilityName() {
        return "Smite (" + smiteCharges + " left)";
    }
}
