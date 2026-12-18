package game.battle;

/**
 * A monster as it exists inside a battle: stats, current HP and four moves.
 * Contains no rendering code.
 */
public class BattleMonster {

    /** Every monster has exactly this many moves (Pokémon-style). */
    public static final int MOVE_COUNT = 4;

    /** Command index reserved for the fallback, outside the four regular slots. */
    public static final int FALLBACK_INDEX = MOVE_COUNT;

    private final String name;

    private final int maxHp;
    private int currentHp;

    private final int attack;
    private final int defense;
    private final int speed;

    private final MoveInstance[] moves;
    private final MoveInstance fallback = new MoveInstance(BattleMove.FALLBACK);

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
            if (move == BattleMove.FALLBACK) {
                throw new IllegalArgumentException("The fallback cannot occupy a regular move slot.");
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

    /** Returns the number of regular moves in the battle menu. */
    public int getMoveCount() {
        return Math.min(moves.length, MOVE_COUNT);
    }

    /** Returns true only when every regular move has less SP than its cost. */
    public boolean needsFallback() {
        for (int index = 0; index < getMoveCount(); index++) {
            if (moves[index].hasEnoughSp()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Resolves a battle command without spending SP or replacing a learned move.
     * Regular moves still undergo an SP check when the action executes.
     *
     * @param index regular move slot or {@link #FALLBACK_INDEX}
     * @return the selected instance, or null for an invalid slot or premature fallback
     */
    public MoveInstance getActionMove(int index) {
        if (index == FALLBACK_INDEX) {
            return needsFallback() ? fallback : null;
        }
        if (index < 0 || index >= getMoveCount()) {
            return null;
        }
        return moves[index];
    }
}