public abstract class Player extends GameCharacter {
    private int gold;
    private Weapon equippedWeapon;
    private Armor equippedArmor;

    public Player(String name, String description, int maxHitPoints, int str, int dex, int wis, int cha, int attack) {
        super(name, description, maxHitPoints, str, dex, wis, cha, attack);
        this.gold = 0;
    }

    public abstract void useAbility(GameCharacter target);

    public int rollPersuasion() {
        int roll = (int)(Math.random() * 20) + 1;
        int total = roll + getCha() / 2;
        System.out.println(getName() + " rolls a " + roll + " for a total of " + total + "!");
        return total;
    }

    public int getGold() {
        return gold;
    }

    public void addGold(int amount) {
        gold = gold + amount;
        System.out.println("You found " + amount + " gold!");
    }

    public boolean spendGold(int amount) {
        if (gold >= amount) {
            gold = gold - amount;
            return true;
        } else {
            return false;
        }
    }

    public void equipWeapon(Weapon weapon) {
        this.equippedWeapon = weapon;
        System.out.println("You equip the " + weapon.getName() + "!");
    }

    @Override
    public void dealDamage(GameCharacter target) {
        if (equippedWeapon != null) {
            System.out.println("You swing your " + equippedWeapon.getName() + "!");
            target.takeDamage(getAttack() + equippedWeapon.getDamage(), equippedWeapon.getDamageType());
        }
        else {
            super.dealDamage(target);
        }
    }

    public void equipArmor(Armor armor) {
        this.equippedArmor = armor;
        System.out.println("You equip the " + armor.getName() + "!");
    }

    @Override
    public void takeDamage(int damage) {
        if (equippedArmor != null) {
            damage = damage - equippedArmor.getDefense();
            if (damage < 1) {
                damage = 1;
            }
        }
        super.takeDamage(damage);
    }
}