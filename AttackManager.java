import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Manages cyber attack lifecycles, timers, and player responses. */
public class AttackManager {

    private static final double INITIAL_ATTACK_DELAY = 4.0;
    private static final double DEFAULT_ATTACK_DURATION = 30.0;
    private static final double WRONG_ANSWER_PENALTY = 5.0;

    private static final double POST_MITIGATION_DELAY = 7.0;
    private static final int POINTS_PER_QUESTION = 100;
    private static final int QUESTIONS_TO_MITIGATE = 3;

    private static final int MIN_OPTION_INDEX = 0;
    private static final int MAX_OPTION_INDEX = 2;
    private static final String MSG_TIME_EXPIRED = "TIME EXPIRED! CYBER CITY WAS BREACHED.";

    private static final String MSG_REACH_BUILDING = "Reach the attacked building first!";
    private static final String MSG_NEXT_QUESTION = "CORRECT! +100 POINTS. NEXT QUESTION!";
    private static final String MSG_WRONG_ANSWER = "WRONG ANSWER! 5 SECONDS PENALTY.";

    private static final String SUFFIX_UNDER_ATTACK = " IS UNDER ATTACK!";
    private static final String PREFIX_SUCCESS = "SUCCESS! ";
    private static final String SUFFIX_MITIGATED = " HAS BEEN MITIGATED!";

    private static final int STREAK_BONUS_POINTS = 50;
    private static final int STREAK_THRESHOLD = 3;
    private static final double MIN_ATTACK_DURATION = 15.0;
    private static final double DURATION_STEP_REDUCTION = 2.0;

    public double attackRemaining = 0;
    public double nextAttackIn = INITIAL_ATTACK_DELAY;
    public BuildingInfo activeAttack = null;

    public int currentStreak = 0;
    public int bestStreak = 0;
    public int totalMitigated = 0;
    public int totalBreaches = 0;

    private BuildingInfo lastAttackedBuilding = null;

    /** Resets all timers and clears active building attack state. */
    public void reset() {
        if (activeAttack != null) {
            activeAttack.attacked = false;
            activeAttack.completed = 0;
        }

        attackRemaining = 0;
        nextAttackIn = INITIAL_ATTACK_DELAY;
        activeAttack = null;

        currentStreak = 0;
        bestStreak = 0;
        totalMitigated = 0;
        totalBreaches = 0;

        lastAttackedBuilding = null;
    }

    /** Updates active attack timer or cooldown between attacks. */
    public void update(double dt, GamePanel panel) {
        if (panel == null || panel.gameOver) return;
        if (dt <= 0) return;

        if (activeAttack != null) {
            attackRemaining -= dt;

            if (attackRemaining <= 0) {
                triggerGameOver(panel);
            }
        } else {
            nextAttackIn -= dt;
            if (nextAttackIn <= 0) {
                launchAttack(panel);
            }
        }
    }

    /** Selects a target building and initiates a new cyber attack. */
    public void launchAttack(GamePanel panel) {
        if (panel == null || panel.buildings == null || panel.buildings.isEmpty()) return;
        if (activeAttack != null) return;

        List<BuildingInfo> available = new ArrayList<>(panel.buildings);
        if (available.size() > 1 && lastAttackedBuilding != null) {
            available.remove(lastAttackedBuilding);
        }
        Collections.shuffle(available);

        if (available.isEmpty()) return;

        activeAttack = available.get(0);
        lastAttackedBuilding = activeAttack;
        activeAttack.attacked = true;
        activeAttack.completed = 0;

        attackRemaining = getScaledAttackDuration();
        panel.status = activeAttack.name + SUFFIX_UNDER_ATTACK;
    }

    /** Evaluates the player's selected answer and updates score or penalty. */
    public void chooseOption(int selected, GamePanel panel) {
        if (panel == null || panel.gameOver || activeAttack == null) return;
        if (activeAttack.completed >= QUESTIONS_TO_MITIGATE) return;

        if (!panel.nearAttackedBuilding) {
            panel.status = MSG_REACH_BUILDING;
            return;
        }

        if (!isValidOption(selected)) return;
        if (activeAttack.questions == null) return;
        if (activeAttack.completed < 0 || activeAttack.completed >= activeAttack.questions.length) return;

        Question current = activeAttack.questions[activeAttack.completed];
        if (current == null) return;

        if (selected == current.correct) {
            panel.score += POINTS_PER_QUESTION;
            activeAttack.completed++;
            currentStreak++;

            if (currentStreak > bestStreak) {
                bestStreak = currentStreak;
            }
            if (currentStreak >= STREAK_THRESHOLD) {
                panel.score += STREAK_BONUS_POINTS;
            }

            if (activeAttack.completed == QUESTIONS_TO_MITIGATE) {
                totalMitigated++;
                panel.status = PREFIX_SUCCESS + activeAttack.name + SUFFIX_MITIGATED;
                activeAttack.attacked = false;
                activeAttack = null;

                nextAttackIn = POST_MITIGATION_DELAY;
                attackRemaining = 0;
                panel.nearAttackedBuilding = false;
            } else {
                panel.status = MSG_NEXT_QUESTION;
            }
        } else {
            attackRemaining -= WRONG_ANSWER_PENALTY;
            panel.status = MSG_WRONG_ANSWER;
            currentStreak = 0;

            if (attackRemaining <= 0) {
                triggerGameOver(panel);
            }
        }
    }

    /** Triggers game over state when attack timer expires. */
    private void triggerGameOver(GamePanel panel) {
        if (panel == null) return;

        attackRemaining = 0;
        panel.gameOver = true;
        totalBreaches++;
        panel.status = MSG_TIME_EXPIRED;
    }

    /** Checks whether the selected answer index is within valid bounds. */
    private boolean isValidOption(int selected) {
        return selected >= MIN_OPTION_INDEX && selected <= MAX_OPTION_INDEX;
    }

    /** Returns true if a cyber attack is currently in progress. */
    public boolean isAttackActive() {
        return activeAttack != null;
    }

    /** Returns remaining seconds for the current active attack. */
    public double getAttackRemaining() {
        return attackRemaining;
    }

    /** Returns cooldown seconds remaining before the next attack begins. */
    public double getNextAttackIn() {
        return nextAttackIn;
    }

    /** Calculates attack duration scaled by total mitigated attacks. */
    public double getScaledAttackDuration() {
        return Math.max(MIN_ATTACK_DURATION, DEFAULT_ATTACK_DURATION - (totalMitigated * DURATION_STEP_REDUCTION));
    }

    /** Returns the current consecutive correct answer streak. */
    public int getCurrentStreak() {
        return currentStreak;
    }

    /** Returns the highest consecutive correct answer streak achieved. */
    public int getBestStreak() {
        return bestStreak;
    }

    /** Returns total number of cyber attacks successfully mitigated. */
    public int getTotalMitigated() {
        return totalMitigated;
    }

    /** Returns total number of city breaches caused by expired attacks. */
    public int getTotalBreaches() {
        return totalBreaches;
    }

    /** Returns the currently attacked building, or null if none is active. */
    public BuildingInfo getActiveAttack() {
        return activeAttack;
    }

    /** Returns normalized ratio (0.0 to 1.0) of remaining attack time. */
    public double getAttackProgressRatio() {
        if (activeAttack == null) return 0.0;
        return Math.max(0.0, Math.min(1.0, attackRemaining / getScaledAttackDuration()));
    }

    /** Returns true when remaining attack time is critically low. */
    public boolean isCriticalTime() {
        return activeAttack != null && attackRemaining <= WRONG_ANSWER_PENALTY;
    }

    /** Returns number of questions left to mitigate the active attack. */
    public int getRemainingQuestionsCount() {
        if (activeAttack == null) return 0;
        return Math.max(0, QUESTIONS_TO_MITIGATE - activeAttack.completed);
    }
}