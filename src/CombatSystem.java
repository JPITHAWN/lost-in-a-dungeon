import java.util.Random;

// Design Pattern: Strategy (context for all combat calculations).
// Each method returns a CombatResult instead of storing in static fields,
// eliminating shared mutable state.
public class CombatSystem {
    private static final Random r = new Random();

    // Damage = max(0, (attackPower + bonus) * affinityMultiplier - receiverDefense)
    public static CombatResult attack(Character attacker, Character receiver,
                                      AttackStrategy attack, boolean hit) {
        String info = attack.printAttack(attacker);
        if (hit && !receiver.getTempDodge()) {
            double dmg = Math.max(0,
                    (attacker.getAttackPower() + attack.getAttackDamage())
                    * AffinityLogic.getMultiplier(attacker.getAffinity(), receiver.getAffinity())
                    - (receiver.getDefense() + receiver.getTempDefense()));
            receiver.setHealth(Math.max(0, receiver.getHealth() - dmg));
            return new CombatResult(info, dmg, true, false, false);
        }
        return new CombatResult(info, 0, false, false, false);
    }

    // Applies temporary defense bonus and mana cost; sets dodge flag for defendEvade.
    public static CombatResult defend(Character defender, DefendStrategy defend, boolean evade) {
        String info = defend.printDefend(defender);
        if (defender.getMagicPower() >= defend.getManaCost()) {
            defender.setMagicPower(defender.getMagicPower() - defend.getManaCost());
            defender.setTempDefense(defend.getDefenseIncrease());
        }
        boolean evadeResult = false;
        if (defend instanceof DefendEvade) {
            evadeResult = evade;
            defender.setTempDodge(evade);
        }
        return new CombatResult(info, 0, false, evadeResult, false);
    }

    // Boosts stats at a mana cost; forfeits the turn if mana is insufficient.
    public static CombatResult ability(Character attacker, AbilityStrategy ability) {
        String info = ability.printAbility(attacker);
        if (attacker.getMagicPower() >= ability.getManaCost()) {
            attacker.setMagicPower(attacker.getMagicPower() - ability.getManaCost());
            attacker.setElusion(attacker.getElusion()         + ability.getElusionIn());
            attacker.setHealth(attacker.getHealth()           + ability.getHealthIn());
            attacker.setAttackPower(attacker.getAttackPower() + ability.getAttackIn());
            return new CombatResult(info, 0, false, false, false);
        }
        return new CombatResult(info, 0, false, false, true);
    }

    // Returns true (still in combat) if player elusion <= enemy elusion
    public static boolean flee(double playElusion, double eElusion) {
        return playElusion <= eElusion;
    }

    // Returns true with the given probability out of 100
    public static boolean chanceCalc(int chance) {
        return (r.nextInt(100) + 1 <= chance);
    }

    // Resets per-turn temporary stats at the end of each combat turn
    public static void clearTurnStats(Character character) {
        character.setTempDefense(0.0);
        character.setTempDodge(false);
    }
}
