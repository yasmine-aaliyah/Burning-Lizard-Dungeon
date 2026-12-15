public class Weapon extends Item {
    private int damage;
    private String damageType;

    public Weapon(String name, String description, int damage, String damageType) {
        super(name, description);
        this.damage = damage;
        this.damageType = damageType;
    }

    public int getDamage() {
        return damage;
    }

    public String getDamageType() {
        return damageType;
    }

    @Override
    public void use(Player player) {
        player.equipWeapon(this);
    }
}