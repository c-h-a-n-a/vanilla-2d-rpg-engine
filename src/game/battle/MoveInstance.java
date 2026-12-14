package game.battle;

/**
 * Tracks the remaining stamina of a move in one monster's move slot.
 */
public final class MoveInstance {

    private final BattleMove move;
    private int currentSp;

    /**
     * Creates an instance at full SP.
     *
     * @param move definition for this slot
     */
    public MoveInstance(BattleMove move) {
        if (move == null) {
            throw new IllegalArgumentException("A move instance needs a move definition.");
        }

        this.move = move;
        this.currentSp = move.getMaxSp();
    }

    /** Returns the immutable definition for this slot. */
    public BattleMove getMove() {
        return move;
    }

    /** Returns the maximum SP for this slot. */
    public int getMaxSp() {
        return move.getMaxSp();
    }

    /** Returns the remaining SP for this slot. */
    public int getCurrentSp() {
        return currentSp;
    }

    /** Returns whether this slot has enough SP to use its move. */
    public boolean hasEnoughSp() {
        return currentSp >= move.getSpCost();
    }

    /**
     * Spends SP for one use when the slot can afford the move.
     *
     * @return true if SP was spent
     */
    public boolean tryConsumeSp() {
        if (!hasEnoughSp()) {
            return false;
        }

        currentSp -= move.getSpCost();
        return true;
    }

    /**
     * Restores SP up to the slot's maximum.
     *
     * @param amount SP to restore
     * @throws IllegalArgumentException if amount is negative
     */
    public void restoreSp(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("SP restoration cannot be negative.");
        }

        currentSp += Math.min(amount, getMaxSp() - currentSp);
    }
}
