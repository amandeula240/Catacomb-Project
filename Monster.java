public class Monster {
    private String name;
    private int monsterHealth;
    private int monsterRow;
    private int monsterCol;

    /**
     *
     * @param name string parameter for monster name
     * @param monsterRow // integer parameter for row
     * @param monsterCol // integer parament for col
     */
    public Monster(String name,int monsterRow, int monsterCol) {
        this.name = name;
        this.monsterRow = monsterRow;
        this.monsterCol = monsterCol;
        this.monsterHealth = 25;
    }

    /**
     *
     * @return it returns the
     */
    public String getName() {
        return name;
    }

    /**
     *
     * @param health it sets the health of the monster
     */
    public void setMonsterHealth(int health) {
        this.monsterHealth = health;
    }

    /**
     *
     * @return it returns the monster health
     */
    public int getMonsterHealth() {
        return monsterHealth;
    }

    /**
     *
     * @return it returns the monster row
     */
    public int getMonsterRow() {
        return monsterRow;
    }

    /**
     *
     * @return it returns the monster col
     */
    public int getMonsterCol() {
        return monsterCol;
    }
}
