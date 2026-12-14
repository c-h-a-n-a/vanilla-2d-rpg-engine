package game.battle;

/**
 * A monster as it exists inside a battle: stats, current HP and four moves.
 * Contains no rendering code.
 */
public class BattleMonster {

    /** Every monster has exactly this many moves (Pokémon-style). */
    public static final int MOVE_COUNT = 4;

    private final String name;

    private final int maxHp;
    private int currentHp;

    private final int attack;
    private final int defense;
    private final int speed;

    private final MoveInstance[] moves;

    /**
     * Creates a monster at full HP and initializes each move slot at full SP.
     *
     * @param name    display name
     * @param maxHp   maximum (and starting) HP, must be positive
     * @param attack  attack stat
     * @param defense defense stat
     * @param speed   speed stat, decides who acts first
     * @param moves   move definitions in slot order, normally {@link #MOVE_COUNT}
     */
    public BattleMonster(
            String name,
            int maxHp,
            int attack,
            int defense,
            int speed,
            BattleMove[] moves) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("A monster needs a name.");
        }
        if (maxHp <= 0) {
            throw new IllegalArgumentException("Max HP must be positive.");
        }
        if (moves == null) {
            throw new IllegalArgumentException(
                    "A battle monster must atleast 1 move");
        }
        for (BattleMove move : moves) {
            if (move == null) {
                throw new IllegalArgumentException("Moves cannot be null.");
            }
        }

        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.moves = new MoveInstance[moves.length];
        for (int index = 0; index < moves.length; index++) {
            this.moves[index] = new MoveInstance(moves[index]);
        }
    }

    /** Reduces HP by the given amount; HP never drops below zero. */
    public void takeDamage(int damage) {
        currentHp = Math.max(0, currentHp - Math.max(0, damage));
    }

    /** Restores HP to its maximum. */
    public void restoreFullHp() {
        currentHp = maxHp;
    }

    /** Returns true when HP has reached zero. */
    public boolean isFainted() {
        return currentHp <= 0;
    }

    /** Returns the display name. */
    public String getName() {
        return name;
    }

    /** Returns maximum HP. */
    public int getMaxHp() {
        return maxHp;
    }

    /** Returns current HP. */
    public int getCurrentHp() {
        return currentHp;
    }

    /** Returns the attack stat. */
    public int getAttack() {
        return attack;
    }

    /** Returns the defense stat. */
    public int getDefense() {
        return defense;
    }

    /** Returns the speed stat. */
    public int getSpeed() {
        return speed;
    }

    /**
     * Returns the move definition in the given slot.
     *
     * @param index slot from 0 to {@link #MOVE_COUNT} - 1
     */
    public BattleMove getMove(int index) {
        return getMoveInstance(index).getMove();
    }

    /** Returns a new array of the monster's move definitions in slot order. */
    public BattleMove[] getMoves() {
        BattleMove[] definitions = new BattleMove[moves.length];
        for (int index = 0; index < moves.length; index++) {
            definitions[index] = getMove(index);
        }
        return definitions;
    }

    /**
     * Returns this monster's move instance, which owns the SP for the slot.
     *
     * @param index slot index in the monster's moveset
     * @return the instance owned by this monster
     */
    public MoveInstance getMoveInstance(int index) {
        return moves[index];
    }
}