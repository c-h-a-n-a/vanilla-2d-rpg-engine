package game.battle;

/**
 * One monster using one move on one target during a round.
 * Both the player and the enemy AI produce these.
 *
 * @param attacker the monster performing the move
 * @param defender the monster receiving it
 * @param moveInstance the attacker's selected move slot, including its current SP
 */
public record BattleAction(
        BattleMonster attacker,
        BattleMonster defender,
        MoveInstance moveInstance) {

    /** Returns the move definition used for damage calculation and battle messages. */
    public BattleMove move() {
        return moveInstance.getMove();
    }
}
