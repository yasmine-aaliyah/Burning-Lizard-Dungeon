import java.util.ArrayList;
public class Room {
    private String name;
    private String description;
    private int trapDamage;
    private int gold;
    private ArrayList<Item> loot;
    private ArrayList<Room> doors;
    private Enemy enemy;

    public Room(String name, String description) {
        this.name = name;
        this.description = description;
        this.loot = new ArrayList<>();
        this.doors = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public void setEnemy(Enemy enemy) {
        this.enemy = enemy;
    }

    public void setTrapDamage(int trapDamage) {
        this.trapDamage = trapDamage;
    }

    public void setGold(int gold) {
        this.gold = gold;
    }

    public void addLoot(Item item) {
        loot.add(item);
    }

    public void addDoor(Room room) {
        doors.add(room);
    }

    public void enter(Player player) {
        System.out.println("You've entered " + getName() + ". " + getDescription());
        if (trapDamage > 0) {
            System.out.println("You've walked into a trap!");
            player.takeDamage(trapDamage);
            setTrapDamage(0);
        }
    }

    public void lootRoom (Player player) {
        if (gold == 0 && loot.isEmpty()) {
            System.out.println("There's nothing here.");
            return;
        }
        if (gold > 0) {
            player.addGold(gold);
            setGold(0);
        }
        for (Item item : loot) {
            player.addItem(item);
        }
        loot.clear();
    }

    public void showDoors() {
        if (doors.isEmpty()) {
            System.out.println("There's no way out.");
        }
        else {
            System.out.println("Doors: ");
            for (int i = 0; i < doors.size(); i++) {
                System.out.println((i + 1) + ". " + doors.get(i).getName());
            }
        }
    }

    public Room getDoor(int index) {
        return doors.get(index);
    }

    public int getDoorCount() {
        return doors.size();
    }
}
