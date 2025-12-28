public class Hero {
    private String heroName;
    private String heroType;
    private int heroHealth;
    private int heroRow;
    private int heroCol;
    private int treasureFound;
    private int monstersDefeated;

    /**
     *
     * @param name string parameter for hero name and herotype
     * @param heroType
     */
    public Hero(String name, String heroType) {
        this.heroName = name;
        this.heroType = heroType;
        this.heroHealth = 100;
        this.heroRow = 0;
        this.heroCol = 0;
        this.treasureFound = 0;
        this.monstersDefeated = 0;
    }

    /**
     *
     * @return it returns monsters defeated
     */
    public int getMonstersDefeated() {
        return monstersDefeated;
    }

    /**
     *
     * @param monstersDefeated sets the monstersDefeated
     */
    public void setMonstersDefeated(int monstersDefeated){
        this.monstersDefeated = monstersDefeated;
    }

    /**
     *
     * @return it returns hero name
     *
     */
    public String getHeroName() {
        return heroName;
    }

    /**
     *
     * @return it returns hero type
     */
    public String getHeroType() {
        return heroType;
    }

    /**
     *
     * @param health it sets hero health
     */
    public void setHeroHealth(int health) {
      this.heroHealth = health;
    }

    /**
     *
     * @return it gets the hero health
     */
    public int getHeroHealth() {
        return heroHealth;
    }

    /**
     *
     * @return it returns the hero health
     */
    public int getHeroRow() {
            return heroRow;
    }

    /**
     *
     * @return it gets the hero column
     */
    public int getHeroCol() {
        return heroCol;
    }

    /**
     *
     * @return it returns the get treasure found
     */
    public int getTreasureFound() {
        return treasureFound;
    }

    /**
     *
     * @param treasureCollected it sets for the treasure collected
     */
    public void setTreasureFound(int treasureCollected) {
        this.treasureFound = treasureCollected;
    }

    /**
     * Method to find the monsters defeated
     */
    public void increaseMonstersDefeated() {
        this.monstersDefeated++;
    }

    /**
     *
     * @param newRow it sets the hero row as new row
     * @param newCol it sets the hero col as new col
     */
    public void move(int newRow, int newCol) {
      this.heroRow = newRow;
      this.heroCol = newCol;
    }
}

