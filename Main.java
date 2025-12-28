import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * In this project I have added a Special feature of health and treasure
 * When hero finds health , it gets 7 HP
 * When hero finds treasure, it gets 100 points for one treasure
 * I have used W/A/S/D for moving north,south,west and east
 * I have also shown the number of monsters defeated
 * I have added feature of giving a user to choose their choice of hero character
 * I have also displayed catacomb map and I have used uni code for emojis for health, treasure , exit door and hero  to look more interactive
 */

// https://www.w3schools.com/java/java_classes.asp
// Learned more about classes from this site
public class Main {

    /**
     * It handles the movement and interaction of the hero in the catacomb
     * Hero moves , fights with the monsters, looses health after every one move
     *
     * @param hero       hero basically moves north, west, south and east and gets to exit point
     * @param catacomb   2D map representing the catacomb
     * @param size       the size of catacomb
     * @param monsters   lists of monsters present in the catacomb
     * @param healthList list of health items placed
     */
    // Movement method for handling the up, down, right and left
    public static void movement(Hero hero, String[][] catacomb, int size, ArrayList<Monster> monsters, ArrayList<Health> healthList) {
        Scanner sc = new Scanner(System.in);
        boolean gameRunning = true;
        // Game loop runs until player wins or loss
        while (gameRunning) {
            displayCatacomb(catacomb, size); // Calling the displayCatacomb method to display the catacomb
            System.out.println(hero.getHeroName() + " is at (" + hero.getHeroRow() + " , " + hero.getHeroCol() + ")" + " with " + hero.getHeroHealth() + " health");
            smellNearByMonsters(hero, monsters); // Calling smellNearByMonsters to check the monsters nearby
            System.out.println("Enter your move (W/A/S/D) for North, west, south and east: "); // Ask user for a move
            char move = sc.next().charAt(0); // It reads the move input

            int oldRow = hero.getHeroRow(); // It stores the old row position
            int oldCol = hero.getHeroCol(); //It stores the old column position
            int newRow = oldRow; // Initialize new row
            int newCol = oldCol; // Initialize new column

            // Checking for the valid moves
            if (move == 'W' || move == 'w') {
                newRow--; // It moves up/north
            } else if (move == 'S' || move == 's') {
                newRow++; //It moves down/south
            } else if (move == 'A' || move == 'a') {
                newCol--;// It moves left/west
            } else if (move == 'D' || move == 'd') {
                newCol++; // It moves right/east
            } else {
                System.out.println("Invalid move"); // If move is invalid
                continue; // It skips to the next loop iteration
            }

            // Checking for the out of bounds
            if (newRow < 0) {
                System.out.println("You can't move that direction"); // It checks the Top bound
                continue;
            } else if (newRow >= size) {
                System.out.println("You can't move that direction"); // It checks for bottom bound
                continue;
            } else if (newCol < 0) {
                System.out.println("You can't move that direction"); // It checks for left bound
                continue;
            } else if (newCol >= size) {
                System.out.println("You can't move that direction"); // It checks for right bound
                continue;

            }
            catacomb[oldRow][oldCol] = "[  ]"; // Clears the old position
            hero.move(newRow, newCol); // Updates the hero's position
            hero.setHeroHealth(hero.getHeroHealth() - 2); // Decrease health by 2 when moving one move
            attackMonster(hero, catacomb, size, monsters, newRow, newCol); // Calling attackMonster method for handling the battle between monster and hero
            collectHealth(catacomb, hero); // Calling collectHealth method for collecting the health as the hero steps into the tile containing health
            collectTreasure(catacomb, hero); // / Calling collectTreasure method for collecting the treasure as the hero steps into the tile containing treasure
            // If the health of hero is zero, then hero dies
            if (hero.getHeroHealth() <= 0) {
                System.out.println("You lost the battle!"); // Displays the message
                break;
            }

            catacomb[newRow][newCol] = "[" + hero.getHeroType() + "]"; // Update the new row and new column as the hero moves
            // If the hero reaches to the exit point , then the following messages is displayed
            if (newRow == size - 1 && newCol == size - 1) {
                System.out.println("-------------------------------------------------------------------------------------------------");
                System.out.println("Congratulations! " + hero.getHeroName() + "you escaped the catacomb"); // Congratulations message
                System.out.println("HP Left: " + hero.getHeroHealth()); // Health message
                System.out.println("Treasure found: " + hero.getTreasureFound() + " points"); // Treasure found message
                System.out.println("Total monsters defeated: " + hero.getMonstersDefeated()); // Total number of monsters defeated
                break;
            }
        }
    }


    /**
     * It handles the battles between hero and monster
     *
     * @param hero     hero fighting with monsters and escaping the catacomb
     * @param catacomb the map representing the catacomb
     * @param size     size of catacomb or map
     * @param monsters List of monsters
     * @param row      Row where hero moved
     * @param col      Column where hero moved
     */

    // Attack Monster method for battle between monster and hero
    public static void attackMonster(Hero hero, String[][] catacomb, int size, ArrayList<Monster> monsters, int row, int col) {
        // For Loop for finding the size of monsters
        for (int i = 0; i < monsters.size(); i++) {
            Monster monster = monsters.get(i);
// The battle starts here between hero and monster
            if (monster.getMonsterRow() == row && monster.getMonsterCol() == col) {
                System.out.println("You encountered a " + monster.getName());
                System.out.println("------------The Battle Begins-----------");
                System.out.println(hero.getHeroName() + " HP: " + hero.getHeroHealth() + " | " + monster.getName() + " HP: " + monster.getMonsterHealth());
                Random rand = new Random(); // Generates a random number for setting the damage given to hero by monster and damage given to monster by hero

                // While loop gets started here until monster or hero looses the battle
                while (monster.getMonsterHealth() > 0 && hero.getHeroHealth() > 0) {
                    int damageToMonster = rand.nextInt(10) + 1; // Maximum damage to monster by hero
                    int damageToHero = rand.nextInt(5) + 1; // Maximum damage to hero by monster
                    // Calculation for deducting the health of monsters and hero
                    monster.setMonsterHealth(monster.getMonsterHealth() - damageToMonster);
                    hero.setHeroHealth(hero.getHeroHealth() - damageToHero);
                    // It makes sure that the health of monsters doesn't exceed 0 and displays negative numbers
                    if (monster.getMonsterHealth() < 0) {
                        monster.setMonsterHealth(0);
                    }
                    System.out.println(hero.getHeroName() + " HP: " + hero.getHeroHealth() + " | " + monster.getName() + " HP: " + monster.getMonsterHealth()); // Displasy the message
                }
                // If the health of hero gets to 0 , hero looses the battle
                if (hero.getHeroHealth() > 0) {
                    System.out.println("You defeated the " + monster.getName() + "!"); // Display the messaeg
                    hero.increaseMonstersDefeated(); // counts the number of monsters defeated
                    monsters.remove(monster); // It removes the monster after being defeated
                    return;
                }
            }
        }
    }

    /**
     * It basically Checks the adjacent tiles and finds the number of nearby monsters
     *
     * @param hero     ero basically moves north, west, south and east and gets to exit point and has special power of smelling the monsters
     * @param monsters List of monsters
     */

    // Smell Nearby method to check the monsters nearby
    public static void smellNearByMonsters(Hero hero, ArrayList<Monster> monsters) {
        int heroRow = hero.getHeroRow(); // Get hero's current row
        int heroCol = hero.getHeroCol(); // Get hero's current col
        int count = 0; // Count variable to keep the track of the number of nearby monsters

        // Loop through all monsters in the list
        for (int i = 0; i < monsters.size(); i++) {
            Monster monster = monsters.get(i); // Get the current monsters from the list

            int monsterRow = monster.getMonsterRow(); // Get the row position of the monsters
            int monsterCol = monster.getMonsterCol(); // Get the columns position of the monsters
// Check if the monster is adjacent to the hero(North, down, west or east)/(up, down, left or right)
            if (monsterRow == heroRow - 1 && monsterCol == heroCol) { // Monster is above the hero
                count++; // Increment count if monster is adjacent
            } else if (monsterRow == heroRow + 1 && monsterCol == heroCol) { // Monster is below the hero
                count++;// Increment count if monster is adjacent
            } else if (monsterRow == heroRow && monsterCol == heroCol + 1) { // Monster is to the right of hero
                count++;// Increment count if monster is adjacent
            } else if (monsterRow == heroRow && monsterCol == heroCol - 1) { // Monster is to the left of hero
                count++;// Increment count if monster is adjacent
            }
        }
        // If there are any nearby monsters displays the following message
        if (count > 0) {
            System.out.println("You smell " + count + " monsters nearby");
        }

    }

    /**
     * @param catacomb 2D Map for catacomb
     * @param size     size of the map
     * @return list of health items
     */
    // Method for placing health
    public static ArrayList<Health> placeHealth(String[][] catacomb, int size) {
        Random rand = new Random(); // Generates the random numebr
        int totalRooms = size * size; // Total number of rooms in the map
        int numberOfHealth = totalRooms / 10; // Total number of health to be placed in the map
        ArrayList<Health> healthList = new ArrayList<>(); // Stores the health list

        // Loop through the number of health items to place
        for (int i = 0; i < numberOfHealth; i++) {
            int healthRow = 0;  // Initializing health Col to 0
            int healthCol = 0; // Initializing health Col to 0

            boolean isValidPosition = false; // checks the valid position
            // While loop gets started
            while (!isValidPosition) {
                healthRow = rand.nextInt(size); // Generates the random row size
                healthCol = rand.nextInt(size); // Generates the random col size

                // Checks whether the health item is not placed at invalid position
                if (healthRow == 0 && healthCol == 0) { // Check if the health is placed at the beginning of map , where hero is placed
                    isValidPosition = false;
                } else if (healthRow == size - 1 && healthCol == size - 1) { // Check it the health is placed at the exit of mpa, where exit of the catacomb is placed
                    isValidPosition = false;
                } else if (!catacomb[healthRow][healthCol].equals("[  ]")) { // Checks if the room is already occupied
                    isValidPosition = false;
                } else { // Founds the valid position
                    isValidPosition = true;
                }
            }
            catacomb[healthRow][healthCol] = "[\uD83D\uDC8A]"; // Displays the health in randomly allocated tiles in the map

        }
        return healthList;
    }

    /**
     * If the hero steps in the tile that has health, it gets healed by 7
     *
     * @param catacomb 2D map
     * @param hero     hero basically moves north, west, south and east and gets to exit point
     */

    // Method to collect health and add to the health of hero
    public static void collectHealth(String[][] catacomb, Hero hero) {
        int heroRow = hero.getHeroRow(); // Get the hero's current row
        int heroCol = hero.getHeroCol(); // Get the hero's current col
// Checking if hero steps into any of the tile containing health
        if (catacomb[heroRow][heroCol].equals("[\uD83D\uDC8A]")) {
            if (hero.getHeroHealth() < 100) { // Checks if the hero is below 100
                int health = 7; // Health amount her health
                int newHealth = hero.getHeroHealth() + health; // Sets the new health
                if (newHealth > 100) {
                    newHealth = 100; // Makes sure that the health doesn't exceed 100
                }
                hero.setHeroHealth(newHealth); // New health of hero
                System.out.println(hero.getHeroName() + " you have found healing item"); // Displays the message
                System.out.println(hero.getHeroName() + " you have healed " + newHealth); // Displays the message
            } else {
                System.out.println(hero.getHeroName() + " you're health is full"); // Displays the message when the health of hero is full
            }
            catacomb[heroRow][heroCol] = "[  ]"; // Removing the health from the map
        }

    }

    /**
     * It randomly places the treasure items on the map
     *
     * @param catacomb 2D map for catacomb
     * @param size     size of the catacomb
     * @return list of treasures
     */
// Method to place the treasure
    public static ArrayList<Treasure> placeTreasure(String[][] catacomb, int size) {
        Random rand = new Random(); // Randomly generates the numbers
        int totalRooms = size * size; // Total number of rooms in the map
        int numberOfTreasures = totalRooms / 8; // Total number of treasures to be places in the map

        ArrayList<Treasure> treasureList = new ArrayList<>(); // Stores the list of treasures in the map
        // Loops through the number of treasure to be placed
        for (int i = 0; i < numberOfTreasures; i++) {
            int treasureRow = 0; // Initializing the treasure row to 0
            int treasureCol = 0; // Initializing the treasure col to 0

            boolean isValidPosition = false; // Checks the valid position
            // While loop gets started
            while (!isValidPosition) {
                treasureRow = rand.nextInt(size); // Randomly generates the size of row
                treasureCol = rand.nextInt(size); // Randomly generates the size of col
                // Checking if the treasure is not placed at invalid position
                if (treasureRow == 0 && treasureCol == 0) { // Check if the treasure is placed at the beginning of map , where hero is placed
                    isValidPosition = false;
                } else if (treasureRow == size - 1 && treasureCol == size - 1) { // Check it the treasure is placed at the exit of mpa, where exit of the catacomb is placed
                    isValidPosition = false;
                } else if (!catacomb[treasureRow][treasureCol].equals("[  ]")) { // Check if the room is already occupied
                    isValidPosition = false;
                } else { // Founds the valid position
                    isValidPosition = true;
                }
            }
            catacomb[treasureRow][treasureCol] = "[\uD83D\uDC8E]"; // Displays the treasure in randomly allocated room in the map
        }

        return treasureList;
    }
// Method

    /**
     * It basically collects the treasure present in the map when hero steps into the tile containing it
     *
     * @param catacomb 2D map
     * @param hero     hero basically moves north, west, south and east and gets to exit point
     */
    // Method to collect the treasure
    public static void collectTreasure(String[][] catacomb, Hero hero) {
        int heroRow = hero.getHeroRow(); // Gets the current hero row
        int heroCol = hero.getHeroCol(); // Gets the current hero col
// Checks when hero steps in the room that contains treasure
        if (catacomb[heroRow][heroCol].equals("[\uD83D\uDC8E]")) {
            int treasurePoints = 100; // Setting Treasure points
            int treasureCollected = hero.getTreasureFound() + treasurePoints; // Adding treasure points
            hero.setTreasureFound(treasureCollected); // Setting the treasure point
            System.out.println(hero.getHeroName() + " you have found " + hero.getTreasureFound() + " points for treasure"); // Displays the message
            catacomb[heroRow][heroCol] = "[  ]"; // Removing the treasure from the map
        }
    }

    /**
     * It basically places the monster in the different places in the map
     *
     * @param catacomb 2D Map
     * @param size     size of Map
     * @return List of placed monster
     */
    // Method to call monsters
    public static ArrayList<Monster> placeMonster(String[][] catacomb, int size) {
        Random rand = new Random(); // Generates the random
        int totalRooms = size * size; // Total number of room
        int numberOfMonsters = totalRooms / 6; // Total number of monsters in the map
        ArrayList<Monster> monsters = new ArrayList<>(); // Stores the monsters list

        // Loop through the number of monsters
        for (int i = 0; i < numberOfMonsters; i++) {
            int monsterRow = 0; // Initialize monster row to 0
            int monsterCol = 0; // Intitialize monster row to 0

            boolean isValidPosition = false; // Checks the valid position
            // While loop gets started
            while (!isValidPosition) {
                monsterRow = rand.nextInt(size); // Generates random number of row
                monsterCol = rand.nextInt(size); // Generates random number of col

                // Checks whether the monster is not placed at invalid position
                if (monsterRow == 0 && monsterCol == 0) { // Check if the monster is placed at the beginning of map , where hero is placed
                    isValidPosition = false;
                } else if (monsterRow == size - 1 && monsterCol == size - 1) { // Check it the monster is placed at the exit of mpa, where exit of the catacomb is placed
                    isValidPosition = false;
                } else if (!catacomb[monsterRow][monsterCol].equals("[  ]")) { // Check if the room is already occupied
                    isValidPosition = false;
                } else { // Founds the valid position
                    isValidPosition = true;
                }
            }

            catacomb[monsterRow][monsterCol] = "[  ]"; // Displays the monsters randomly  allocated in the map
//            catacomb[monsterRow][monsterCol] = "[\uD83D\uDC7A]";
            monsters.add(new Monster("Goblin", monsterRow, monsterCol));
        }
        return monsters;
    }

    /**
     * It displays the 2D map
     *
     * @param catacomb 2D map
     * @param size     Size of map
     */
    // Method to display catacomb
    // https://stackoverflow.com/questions/62077446/escaping-inner-loop-and-go-to-the-outer-loop-after-action-is-done
    // I learned from the above site for displaying map and setting the constant width of the room
    public static void displayCatacomb(String[][] catacomb, int size) {
        // Outer loop iterates over each row of the catacomb
        for (int i = 0; i < size; i++) {
            // Outer loop iterates over each col of the catacomb
            for (int j = 0; j < size; j++) {
                System.out.print(String.format("%-5.5s", catacomb[i][j])); // Ensures each room or tile is printed with the width of 5 Character
            }
            System.out.println();
        }
    }

    /**
     * Main method starts here
     *
     * @param args
     */
    // Main method starts here
    // Learned how to use has next from this site
    // https://www.w3schools.com/java/ref_scanner_hasnextint.asp
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Introductory part or game starts
        System.out.println("          WELCOME TO CATACOMB          ");
        System.out.println(" =======================================");
        System.out.println();
        System.out.println("You find yourself at the entrance of mysterious catacomb");
        System.out.println("Your mission is to navigate through danger and reach to the exit");
        System.out.println();
        System.out.println("Press enter to start your journey....");
        new Scanner(System.in).nextLine(); // Ask user to enter for the next line
        System.out.println("    Your Journey Begins");
        System.out.println("=============================");


        System.out.println("Enter your player name: "); // Asks the user to input their name
        String playerName = sc.nextLine();
        System.out.println(playerName + ", please choose your hero"); // Asks user to choose their choice of hero
        System.out.println("[A] Archer\uD83C\uDFF9");
        System.out.println("[B] Captain Valor\uD83E\uDDB8");
        System.out.println("[C] Samurai\uD83E\uDD77");
        System.out.println("[D] Warrior\uD83D\uDDE1\uFE0F");

        String choosenType = ""; // Initialize the choosentype
        boolean validChoice = false; // checks for the valid choice
        System.out.println("Enter your choice of hero(A/B/C/D): "); // Asks the user to enter the choice of hero they want
// While loops gets started
        while (!validChoice) {
            String input = sc.nextLine().toUpperCase();
            if (input.equals("A")) { // If user chooses A
                choosenType = "\uD83C\uDFF9"; // Archer
                validChoice = true;
            } else if (input.equals("B")) { // If user chooses B
                choosenType = "\uD83E\uDDB8"; // Captain Valor
                validChoice = true;
            } else if (input.equals("C")) { // If user chooses C
                choosenType = "\uD83E\uDD77"; // Samurai
                validChoice = true;
            } else if (input.equals("D")) { // If user chooses D
                choosenType = "\uD83D\uDDE1\uFE0F"; // Warrior
                validChoice = true;
            } else {
                System.out.println("Invalid choice. Please enter(A/B/C/D/): "); // Asks the user again to enter the valid choice
            }
        }

        int size = 0; // Initializing the size to 0
        boolean validSize = false; // Checks for the valid size
// While loop gets started
        while (!validSize) {
            System.out.println(playerName + ", please choose your catacomb size (5-10)"); // Displays the message
            if (sc.hasNextInt()) { // Checks if the next token is integer or not
                size = sc.nextInt(); // It reads the integer input
                sc.nextLine(); // It consumes the new line charcater
                if (size >= 5 && size <= 10) { // If the size is valid
                    validSize = true;

                } else { // If the size doesn't exist
                    System.out.println("Invalid size");
                }
            } else { // Ask user to input a valid choice
                System.out.println("Please enter a valid size");
                sc.nextLine();
            }
        }

        Hero hero = new Hero(playerName, choosenType); // Creating hero object
        String catacomb[][] = new String[size][size]; // 2D Array for string catacomb
        for (int i = 0; i < size; i++) { // Inner loop for row
            for (int j = 0; j < size; j++) { // Inner loop for col
                catacomb[i][j] = "[  ]"; // Displays the room in the catacomb
            }
        }
        catacomb[hero.getHeroRow()][hero.getHeroCol()] = "[" + hero.getHeroType() + "]"; // Hero at (0,0) at the beginning
        catacomb[size - 1][size - 1] = "[\uD83D\uDEAA]"; // The exit door of the catacomb
        ArrayList<Treasure> treasureList = placeTreasure(catacomb, size); // Calling treasure method to place in the map
        ArrayList<Monster> monsters = placeMonster(catacomb, size); // Calling monster method to place in the map
        ArrayList<Health> healthList = placeHealth(catacomb, size); // Calling health method to place in the map
        movement(hero, catacomb, size, monsters, healthList); // Calling movement method
        displayCatacomb(catacomb, size); // Calling display method


    }
}


