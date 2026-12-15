public abstract class GameCharacter {
    // fields: what it knows (private = the "-" on my diagram)
    private String name;
    private String description;
    private int hitPoints;
    private int attack;
    private int str;
    private int dex;
    private int wis;
    private int cha;
    private int maxHitPoints;

    // constructor: runs when a new Game Character is made
    public GameCharacter(String name, String description, int maxHitPoints, int str, int dex, int wis, int cha, int attack) {
        this.name = name;
        this.description = description;
        this.maxHitPoints = maxHitPoints;
        this.hitPoints = maxHitPoints;
        this.str = str;
        this.dex = dex;
        this.wis = wis;
        this.cha = cha;
        this.attack = attack;
    }

    // method: what it does (public = the "+")
    public boolean isAlive() {
        return hitPoints > 0;
    }

    public void takeDamage(int damage) {
        hitPoints = hitPoints - damage;
        if (hitPoints < 0) {
            hitPoints = 0;
        }
        System.out.println(getName() + " takes " + damage + " damage!");
        if (!isAlive()) {
            announceDeath();
        }
    }

    public void announceDeath() {
        System.out.println(name + " has been killed.");
    }

    public void dealDamage(GameCharacter target) {
        target.takeDamage(attack);
    }

    public int getAttack() {
        return attack;
    }

    public int getStr() {
        return str;
    }

    public String getName() {
        return name;
    }

    public int getWis() {
        return wis;
    }

    public int getDex() {
        return dex;
    }

    public void heal(int amount) {
        int hpBefore = hitPoints;
        hitPoints = hitPoints + amount;
        if (hitPoints > maxHitPoints) {
            hitPoints = maxHitPoints;
        }
        int healed = hitPoints - hpBefore;
        System.out.println(getName() + " recovers " + healed + " HP!");
    }

    public int getCha() {
        return cha;
    }

    public String getDescription() {
        return description;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getMaxHitPoints() {
        return maxHitPoints;
    }

    public void takeDamage(int damage, String damageType) {
        takeDamage(damage);
    }
}
