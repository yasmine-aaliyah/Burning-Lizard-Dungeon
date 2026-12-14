public abstract class Player extends GameCharacter {

    public Player(String name, String description, int maxHitPoints, int str, int dex, int wis, int cha, int attack) {
        super(name, description, maxHitPoints, str, dex, wis, cha, attack);
    }

    public abstract void useAbility(GameCharacter target);
}