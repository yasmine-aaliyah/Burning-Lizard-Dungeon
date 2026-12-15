public class Mage extends Player {
    private int spellSlots;

    public Mage(String name) {
        super(name, "A scholar of Arcane who spent years studying under Merlin. They can bend fire and force to their will, but their knees crack climbing up the stairs. Huff, huff, huff, this is why they learn levitation.", 20, 8, 10, 20, 13, 8);
        this.spellSlots = 3;
    }

    @Override
    public void useAbility(GameCharacter target) {
        if (spellSlots > 0) {
            System.out.println(getName() + " sends a fireball to " + target.getName() + " and burns their hair to crisp!");
            target.takeDamage(getAttack() + getWis()/2, "fire");
            spellSlots = spellSlots - 1;
        }
        else {
            System.out.println("You're out of spellslots!");
        }
    }

    @Override
    public String getAbilityName() {
        return "Fireball (" + spellSlots + " left)";
    }
}
