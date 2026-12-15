import java.util.ArrayList;
public class Room {
    private String name;
    private String description;
    private ArrayList<Trap> traps;
    private int gold;
    private ArrayList<Item> loot;
    private ArrayList<Door> doors;
    private Enemy enemy;

    public Room(String name, String description) {
        this.name = name;
        this.description = description;
        this.loot = new ArrayList<>();
        this.doors = new ArrayList<>();
        this.traps = new ArrayList<>();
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

    public void setGold(int gold) {
        this.gold = gold;
    }

    public void addLoot(Item item) {
        loot.add(item);
    }

    public void addDoor(Room destination, String description) {
        doors.add(new Door(destination, description));
    }

    public void enter(Player player) {
        System.out.println("You've entered " + getName() + ". " + getDescription());
        for (Trap trap : traps) {
            System.out.println(trap.getDescription());
            if (trap.getDamage() > 0) {
                player.takeDamage(trap.getDamage());
            }
            if (trap.getGoldChange() > 0) {
                player.addGold(trap.getGoldChange());
            }
            else if (trap.getGoldChange() < 0) {
                player.spendGold(-trap.getGoldChange());
            }
        }
        traps.clear();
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
                System.out.println((i + 1) + ". " + doors.get(i).getDescription());
            }
        }
    }

    public Room getDoor(int index) {
        return doors.get(index).getDestination();
    }

    public int getDoorCount() {
        return doors.size();
    }

    public void addTrap(Trap trap) {
        traps.add(trap);
    }
}
