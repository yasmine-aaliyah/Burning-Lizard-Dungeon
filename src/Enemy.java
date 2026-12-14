public abstract class Enemy extends GameCharacter {

    public Enemy(String name, String description, int maxHitPoints, int str, int dex, int wis, int cha, int attack) {
        super(name, description, maxHitPoints, str, dex, wis, cha, attack);
    }

    public abstract void takeTurn(GameCharacter target);
}
