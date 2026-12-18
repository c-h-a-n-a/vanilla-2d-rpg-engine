package game.battle;

/**
 * Immutable definition of a move a monster can use.
 * A move contains its name, power, targeting type and stamina settings.
 */
public class BattleMove {

    private static final int DEFAULT_MAX_SP = 20;
    private static final int DEFAULT_SP_COST = 1;

    /** Determines which enemy positions a move can target. */
    public enum TargetType {
        MELEE,
        RANGED
    }

    /** Available only when none of the monster's regular moves can be paid for. */
    public static final BattleMove FALLBACK = new BattleMove();

    private final String name;
    private final int power;
    private final TargetType targetType;
    private final  int maxSp;
    private final int spCost;

    /** Creates the single cost-free fallback definition. Regular moves require SP. */
    private BattleMove() {
        this.name = "Last Effort";
        this.power = 2;
        this.targetType = TargetType.MELEE;
        this.maxSp = 0;
        this.spCost = 0;
    }

    /**
     * Creates a melee move with the default stamina settings.
     *
     * @param name display name
     * @param power base power
     */
    public BattleMove(String name, int power) {
        this(name, power, TargetType.MELEE);
    }

    /**
     * Creates a move with an explicit targeting type and default stamina settings.
     *
     * @param name display name
     * @param power base power
     * @param targetType melee or ranged
     */
    public BattleMove(String name, int power, TargetType targetType) {
        this(name, power, targetType, DEFAULT_MAX_SP, DEFAULT_SP_COST);
    }

    /**
     * Creates a move with an explicit targeting type and default stamina settings.
     *
     * @param name display name
     * @param power base power
     * @param targetType melee or ranged
     * @param maxSp maximum SP, must be positive
     * @param spCost SP spent per use, from 1 to maxSP
     */
    public BattleMove(String name, int power, TargetType targetType, int maxSp, int spCost) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("A move needs a name.");
        }
        if (power < 0) {
            throw new IllegalArgumentException("Move power cannot be negative.");
        }
        if (targetType == null) {
            throw new IllegalArgumentException("Move target type cannot be null.");
        }
        if (maxSp <= 0) {
            throw new IllegalArgumentException("Maximum SP must be positive.");
        }
        if (spCost <= 0 || spCost > maxSp) {
            throw new IllegalArgumentException("SP cost must be between 1 and maximum SP.");
        }

        this.name = name;
        this.power = power;
        this.targetType = targetType;
        this.maxSp = maxSp;
        this.spCost = spCost;
    }

    /** Returns the move's display name. */
    public String getName() {
        return name;
    }

    /** Returns the move's base power. */
    public int getPower() {
        return power;
    }

    /** Returns the move's targeting type. */
    public TargetType getTargetType() {
        return targetType;
    }

    /** Returns the maximum SP for each instance of this move. */
    public int getMaxSp() {
        return maxSp;
    }

    /** Returns the SP spent each time this move executes. */
    public int getSpCost() {
        return spCost;
    }
}