public class Skeleton extends Enemy implements Undead {
    private int bonePoints;

    public Skeleton() {
        super("Soki the Skeleton", "A rattling pile of bones who never got the memo that its shift ended a few centuries ago. Its trusty rusty sword is its best friend!", 20, 12, 14, 12, 8, 4);
        this.bonePoints = 4;
    }

    @Override
    public void takeTurn(Player target) {
        if (Math.random() < 0.5) {
            System.out.println("Soki the Skeleton stabs " + target.getName() + " with his prized sword!");
            dealDamage(target);
        }
        else {
            System.out.println("Soki the Skeleton shoots " + target.getName() + " with his favourite arrow!");
            target.takeDamage(3);
        }
    }

    @Override
    public void takeDamage(int damage) {
        takeDamage(damage, "normal");
    }

    @Override
    public void takeDamage(int damage, String damageType) {
        if (damageType.equals("fire") || damageType.equals("bludgeoning")) {
            bonePoints = bonePoints - 1;
        }
        super.takeDamage(damage);
        if (!isAlive()) {
            if (damageType.equals("radiant")) {
                System.out.println("Holy light turns Soki bones to dust.");
            } else if (bonePoints >= 3) {
                System.out.println("Soki's bones rattle on the ground and stick back together!");
                heal(1);
            }
        }
    }

    @Override
    public void announceDeath() {
        System.out.println("Soki collapses into a pile of bones... for now.");
    }
}