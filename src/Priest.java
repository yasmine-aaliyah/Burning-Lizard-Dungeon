public class Priest extends Player {
    private int healingQuota;

    public Priest(String name) {
        super(name, "A devoted servant of the God who heals the wounded and blesses the brave. Their faith can mend the wound, yet can't keep them sane. Oh my Lord, I'm fighting these hooligans in your name!", 25, 10, 10, 20, 18, 5);
        this.healingQuota = 5;
    }

    @Override
    public void useAbility(GameCharacter target) {
        if (healingQuota > 0) {
            System.out.println(getName() + " cleanses themselves from the evil stench of the earth.");
            heal(getWis()/2);
            healingQuota = healingQuota - 1;
        }
        else {
            System.out.println("The Lord asks you to stop picking a fight as a priest!");
        }
    }
}

