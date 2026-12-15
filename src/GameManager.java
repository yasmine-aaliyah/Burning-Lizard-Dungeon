import java.util.Scanner;
public class GameManager {
    private Scanner scanner;
    private Player player;
    private Room currentRoom;
    private boolean gameOver;
    private Room previousRoom;

    public GameManager() {
        this.scanner = new Scanner(System.in);
        this.gameOver = false;
    }

    private void createCharacter() {
        System.out.println("You wake up on a cold stone floor. Your head throbs as you try to get up. What was your name again?");
        String name = scanner.nextLine();
        System.out.println("Choose your class:\n1. Paladin\n2. Mage\n3. Rogue\n4. Priest");
        int choice = getChoice(4);
        if (choice == 1) {
            player = new Paladin(name);
        }
        else if (choice == 2) {
            player = new Mage(name);
        }
        else if (choice == 3) {
            player = new Rogue(name);
        }
        else if (choice == 4) {
            player = new Priest(name);
        }
        System.out.println(player.getDescription());
    }

    private void buildDungeon() {
        Room start = new Room("Cold Cell", "A damp stone room with a rusty door. A small red bottle rolls towards you. A bomb?");
        start.addLoot(new Potion("Small Health Potion", "It tastes like whiskey and smells a little musky.", 4));
        start.setGold(0);

        Room hallway = new Room("Suspicious Hallway", "A long, dark corridor with no end in sight. The floor tiles are grimy and neat, very suspicious.");
        hallway.addTrap(new Trap(2, 15, "Arrows shoot out of the walls! You stumble back and slip on... a bag of coins?"));
        hallway.addTrap(new Trap(2, -6, "The floor tile clicks- a blade swings past your face. You mostly missed it! Some gold fell from your pocket."));
        hallway.addTrap(new Trap(3, 3, "You squat and try to pick up your gold. You didn't see the rock launch at your shoulder!\nYou collapse and crawl along the floor, your hand bumps into something..."));
        hallway.addLoot(new Armor("Tattered leather armor", "More holes than leather. It sure smells like the last adventurer.", 1));
        hallway.addLoot(new Potion("Medium Health Potion", "It tastes like a tart and smells like a fart!", 8));
        hallway.addLoot(new Weapon("Lame Mace", "Dented, wobbly, and slightly sticky. At least your hand got something to hold.", 5, "bludgeoning"));
        hallway.addTrap(new Trap(0, 0, "You crawl the rest of the way on your hands and knees..."));

        Room goblinRoom = new Room("Goblin Den", "A nest made entirely of other people's belongings. Piles of stolen junk scattered everywhere your eyes can see: boots, spoons, little towers stacked with shiny things with a sign that reads 'MINE', a singular sock. It smells like wet dog and old cheese in here. Someone hasn't cleaned their room in a while. You hear a quiet giggling.");
        goblinRoom.setEnemy(new Goblin());
        goblinRoom.setGold(38);
        goblinRoom.addLoot(new Potion("Big Health Potion", "It gives your nose a sharp tickle and great when you're in a pickle!", 16));
        goblinRoom.addLoot(new Potion("Small Health Potion", "It tastes like whiskey and smells a little musky.", 4));
        goblinRoom.addLoot(new Weapon("Dull Old Sword", "It can barely cut meat.", 4, "piercing"));
        goblinRoom.addLoot(new Armor("Slightly Better Leather Armor", "It has more leather this time.", 2));

        Room skeletonRoom = new Room("The Border Post", "A rusted gate with a sign that says 'HALT,' a dusty guard post, a table that holds a half-finished card game for two. One of the chairs is occupied.");
        skeletonRoom.setEnemy(new Skeleton());
        skeletonRoom.setGold(10);
        skeletonRoom.addLoot(new Potion("Medium Health Potion", "It tastes like a tart and smells like a fart!", 8));
        skeletonRoom.addLoot(new Potion("Medium Health Potion", "It tastes like a tart and smells like a fart!", 8));
        skeletonRoom.addLoot(new Armor("Rusty Chestplate", "Nobody polished it in a while.", 3));

        Room zombieRoom = new Room("The Ancient Crypt", "Rows of opened stone coffins line the walls. The smell is something you'll be trying to forget for weeks. The ancient kings of this land rest here in peace. Well, most of them. Something shuffles in the dark.");
        zombieRoom.setEnemy(new Zombie());
        zombieRoom.setGold(88);
        zombieRoom.addLoot(new Potion("Small Health Potion", "It tastes like whiskey and smells a little musky.", 4));
        zombieRoom.addLoot(new Potion("Small Health Potion", "It tastes like whiskey and smells a little musky.", 4));
        zombieRoom.addLoot(new Potion("Small Health Potion", "It tastes like whiskey and smells a little musky.", 4));
        zombieRoom.addLoot(new Weapon("Chipped Ancient Sword", "It's a little chipped, but it's pretty.", 6, "piercing"));

        Room dragonLair = new Room("The Burning Throne", "The cavern glows orange. Mountains of treasure rise to the ceiling, gold coins cover every inch of the floor.\nIn the middle of it all, something enormous is breathing.\n");
        dragonLair.setEnemy(new Dragon());
        dragonLair.setGold(3000);

        Room exit = new Exit();

        start.addDoor(hallway, "A rusty iron door, slightly ajar. Beyond it, a long dark corridor. It's quiet. Too quiet.");
        hallway.addDoor(goblinRoom, "A small, green, wooden door. It's old, creaky, and damp to touch.");
        goblinRoom.addDoor(hallway, "A plain wooden door leading back to the corridor. There are a lot of tiny footprints going in and out of it.");
        goblinRoom.addDoor(skeletonRoom, "A rusted gate with an opened padlock hanging off it. Did Gobi tried to steal the gate too?");
        goblinRoom.addDoor(dragonLair, "A massive iron door behind a pile of junk. Gobi has stacked his treasured as far away as possible from it.");
        hallway.addDoor(skeletonRoom, "A rusty barred gate stood tall. You can hear something rattles behind it.");
        skeletonRoom.addDoor(hallway, "A plain door behind the guard post was ajar. You can see the lond, dark corridor of the hallway.");
        skeletonRoom.addDoor(goblinRoom, "A small, green, wooden door with a crooked handle. Someone has scratched 'KEEP OUT' into it.");
        skeletonRoom.addDoor(zombieRoom, "A stone slab of a door, half covered by an old 'RESTRICTED' sign. The smell gets worse the closer you get.");
        skeletonRoom.addDoor(dragonLair, "A huge iron door looms behind the rusted gate. Hanging on it was a very old sign that says 'DO NOT ENTER.'");
        hallway.addDoor(zombieRoom, "A heavy stone door carved with beautiful carvings. A weird, musty smell creeps out from underneath.");
        zombieRoom.addDoor(hallway, "A heavy door leading back to the hallway. Compared to this place, even the trap corridor sounds nice.");
        zombieRoom.addDoor(skeletonRoom, "An old iron gate with bars that bent outward. You hear a faint rattle, like someone shuffling cards.");
        zombieRoom.addDoor(dragonLair, "A tall iron door at the back of one of the crypt. The stone around it has cracked from the heat seeping underneath.");
        hallway.addDoor(dragonLair, "A huge iron door at the very end of the corridor. It's warm to the touch, and there's a faint glow under it. Surely nothing bad is behind a glowing door.");
        dragonLair.addDoor(goblinRoom, "A small green door, scorched black around the edges.");
        dragonLair.addDoor(skeletonRoom, "A rusty gate across the cavern, its edges glowed red from the heat. A tired voice behind it mutters 'halt' to no one.");
        dragonLair.addDoor(zombieRoom, "A heavy stone door in the far wall, it was the only cool spot in the whole cavern. It smells like something died in there.");
        dragonLair.addDoor(exit, "A narrow crack in the cavern wall, with daylight seeping through the opening from the other side. It was the first daylight you've seen in forever.");

        currentRoom = start;
    }

    public void start() {
        System.out.println("Welcome to the Burning Lizard Dungeon!");
        createCharacter();
        buildDungeon();

        while (!gameOver) {
            currentRoom.enter(player);
            if (!player.isAlive()) {
                System.out.println("GAME OVER");
                gameOver = true;
                break;
            }
            if (currentRoom instanceof Exit) {
                gameOver = true;
                break;
            }

            Enemy enemy = currentRoom.getEnemy();
            if (enemy != null) {
                boolean fled = fight(enemy);
                if (!player.isAlive()) {
                    System.out.println("GAME OVER");
                    gameOver = true;
                    break;
                }
                if (fled) {
                    continue;
                }
            }

            roomMenu();
        }
    }

    private void roomMenu() {
        while (true) {
            System.out.println("What do you do?\n1. Search the room\n2. Check your bag\n3. Choose a door\n4. Use an Item");
            int choice = getChoice(4);
            if (choice == 1) {
                currentRoom.lootRoom(player);
            }
            else if (choice == 2) {
                player.showInventory();
            }
            else if (choice == 3 ) {
                currentRoom.showDoors();
                int door = getChoice(currentRoom.getDoorCount());
                previousRoom = currentRoom;
                currentRoom = currentRoom.getDoor(door - 1);
                return;
            }
            else {
                player.showInventory();
                if (player.getInventorySize() > 0) {
                    int item = getChoice(player.getInventorySize());
                    player.useItem(item - 1);
                }
            }
        }
    }

    private boolean fight(Enemy enemy) {
        System.out.println(enemy.getDescription());
        if (enemy instanceof Negotiable) {
            System.out.println("1. Fight\n2. Try to talk");
            int talk = getChoice(2);
            if (talk == 2) {
                Negotiable talker = (Negotiable) enemy;
                if (talker.negotiate(player)) {
                    int price = 10;
                    if (enemy instanceof Dragon) {
                        price = player.getGold();
                    }
                    System.out.println("Pay " + enemy.getName() + " " + price + " gold?\n1. Yes\n2. No");
                    int pay = getChoice(2);
                    if (pay == 1) {
                        if (player.spendGold(price)) {
                            System.out.println(enemy.getName() + " takes your gold and lets you go.");
                            if (enemy instanceof Dragon) {
                                currentRoom.setGold(0);
                            }
                            currentRoom.setEnemy(null);
                            return false;
                        }
                        else {
                            System.out.println("You don't have enough gold! " + enemy.getName() + " attacks!");
                        }
                    }
                }
            }
        }
        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("You: " + player.getHitPoints() + "/" + player.getMaxHitPoints() + " HP | "
                    + enemy.getName() + ": " + enemy.getHitPoints() + "/" + enemy.getMaxHitPoints() + " HP");
            System.out.println("Menu:\n1. Attack\n2. " + player.getAbilityName() + "\n3. Use Item\n4. Run");
            int choice = getChoice(4);
            if (choice == 1) {
                player.dealDamage(enemy);
            }
            else if (choice == 2) {
                player.useAbility(enemy);
            }
            else if (choice == 3) {
                player.showInventory();
                if (player.getInventorySize() > 0) {
                    int item = getChoice(player.getInventorySize());
                    player.useItem(item - 1);
                }
            }
            else if (choice == 4) {
                if (Math.random() < 0.5) {
                    System.out.println("You turn and run back the way you came!");
                    currentRoom = previousRoom;
                    return true;
                }
                else {
                    System.out.println(enemy.getName() + " blocks your escape!");
                }
            }
            if (enemy.isAlive()) {
                enemy.takeTurn(player);
            }
        }

        if (!enemy.isAlive()) {
            System.out.println("You defeated " + enemy.getName() + "!");
            currentRoom.setEnemy(null);
        }
        return false;
    }

    private int getChoice(int max) {
        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= max) {
                    return choice;
                }
            }
            catch (NumberFormatException e) {
            }
            System.out.println("Please enter a number between 1 and " + max + ".");
        }
    }
}