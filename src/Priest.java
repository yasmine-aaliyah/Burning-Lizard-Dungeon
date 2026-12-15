public class Priest extends Player {
    private int healingQuota;

    public Priest(String name) {
        super(name, "A devoted servant of the God who heals the wounded and blesses the brave. Their faith can mend the wound, yet can't keep them sane. My Lord! I'm fighting these hooligans in your name!", 25, 10, 10, 20, 18, 5);
        this.healingQuota = 5;
    }

    @Override
    public void useAbility(GameCharacter target) {
        if (healingQuota > 0) {
            if (target instanceof Undead) {
                System.out.println("Holy light burns " + target.getName() + ", abomination of evil!");
                target.takeDamage(getAttack() + getWis() / 2, "radiant");
            }
            else {
                System.out.println(getName() + " cleanses themselves from the evil stench of the earth.");
                heal(getWis() / 2);
            }
            healingQuota = healingQuota - 1;
        }
        else {
            System.out.println("God is asking you to stop picking a fight as a priest.");
        }
    }

    @Override
    public void dealDamage(GameCharacter target) {
        System.out.println(getName() + " yells \"FOR MY LORD!\" and smacks " + target.getName() + " with holy light. Somewhere above, the heavens quiver.");
        target.takeDamage(getAttack() + getWis() / 4, "radiant");
        if (Math.random() < 0.25) {
            System.out.println("God is asking you to stop dragging His name in a fight.");
        }
    }

    @Override
    public String getAbilityName() {
        return "Prayer (" + healingQuota + " left)";
    }
}

